package in.astrosatyaski.Web.controllers;

import in.astrosatyaski.Web.Responses.AuthenticationResponse;
import in.astrosatyaski.Web.requests.AuthenticationRequest;
import in.astrosatyaski.Web.requests.RegisterCredentialsRequest;
import in.astrosatyaski.Web.services.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthControllers {

    private final AuthenticationService authService;

    @PostMapping("/authenticate")
    public AuthenticationResponse authenticate(@RequestBody AuthenticationRequest request) {

        return authService.authenticate(request);
    }

    @PostMapping("/register")
    public AuthenticationResponse register(@RequestBody RegisterCredentialsRequest credentialsRequest) {
        return authService.register(credentialsRequest);
    }

}
