package in.astrosatyaski.Web.services;

import in.astrosatyaski.Web.Responses.AuthenticationResponse;
import in.astrosatyaski.Web.module.Credentials;
import in.astrosatyaski.Web.module.Role;
import in.astrosatyaski.Web.repository.CredentialRepository;
import in.astrosatyaski.Web.requests.AuthenticationRequest;
import in.astrosatyaski.Web.requests.RegisterCredentialsRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final CredentialRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Value("${master.username}")
    private String masterUsername;

    @Value("${master.password}")
    private String masterPassword;


    public AuthenticationResponse register(RegisterCredentialsRequest request) {

        try{
            String mUsername = request.getMasterUsername();
            String mPassword = request.getMasterPassword();
            if(mUsername!=null && mUsername.equalsIgnoreCase(masterUsername)){
                if(mPassword!=null && mPassword.equals(masterPassword)){
                    var credentials = in.astrosatyaski.Web.module.Credentials.builder()
                            .username(request.getUsername())
                            .password(passwordEncoder.encode(request.getPassword()))
                            .role(Role.ADMIN)
                            .build();

                    repository.save(credentials);
                    var jwtToken=jwtService.generateToken(credentials);
                    return AuthenticationResponse
                            .builder()
                            .token(jwtToken)
                            .message("SUCCESS")
                            .build();
                }

                return AuthenticationResponse.builder().message("INVALID PASSWORD").build();
            }
            return AuthenticationResponse.builder().message("INVALID USERNAME").build();
        } catch (Exception e) {
            return AuthenticationResponse.builder().message("ERROR").build();
        }


    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        var user = repository.findByUsername(request.getUsername()).orElse(null);
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse
                .builder()
                .token(jwtToken)
                .build();
    }

    //only use from backend
    public String refreshToken(String token) {
        String username=jwtService.extractusername(token);

        var user = repository.findByUsername(username).orElse(null);
        try{
            return jwtService.generateToken(user);
        }catch(Exception e){
            return null;
        }


    }
}
