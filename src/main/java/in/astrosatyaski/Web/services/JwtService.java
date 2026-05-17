package in.astrosatyaski.Web.services;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.aop.AopAutoConfiguration;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.key}")
    private String SECRET;

    private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    public String extractusername(String token) {return extractsClaims(token, Claims::getSubject);}

    public String generateToken(String orderSecret,String orderId,int serviceId,String service,long clientId) {
        Map<String,String> claims=new HashMap<>();

        claims.put("id", orderId);
        claims.put("sid", String.valueOf(serviceId));
        claims.put("ser", service);
        claims.put("sec",orderSecret);
        claims.put("cid", String.valueOf(clientId));


        long millis = System.currentTimeMillis();
        Date now = new Date(millis);
        Date exp = new Date(millis + 1000L * 60 * 60 * 24 * 7);


        return Jwts
                .builder()
                .header()
                .add("typ","jwt")
                .and()
                .claims(claims)
                .signWith(key)
                .issuedAt(now)
                .expiration(exp)
                .compact();
    }

    public String generateToken(UserDetails userDetails) {
        return generateToken(new HashMap<>(), userDetails);
    }

    public String generateToken(
            Map<String, Object> extraClaims,
            UserDetails userDetails
    )
    {
        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*24))
                .signWith(key)
                .compact();
    }

    public boolean verifyAndValidateToken(String token) {

        Jwt<?,?> jwt;

        try{
            jwt=Jwts.parser().verifyWith(key).build().parseSignedClaims(token);
            Claims claims = extractClaims(token);
            Date exp =  claims.getExpiration();
            return !exp.before(new Date());
        }catch (JwtException e){
            return false;
        }

    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractusername(token);
        boolean found = username.equals(userDetails.getUsername());
        boolean expired=isTokenExpired(token);
        return found && !expired;
    }


    private boolean isTokenExpired(String token) {
        Date date = new Date();
        return extractExpiration(token).before(date);
    }

    private Date extractExpiration(String token) {
        return extractsClaims(token, Claims::getExpiration);
    }

    public Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    public <T> T extractsClaims(String token, Function<Claims, T> claimsResolver) {
        final Claims claims=extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }



}
