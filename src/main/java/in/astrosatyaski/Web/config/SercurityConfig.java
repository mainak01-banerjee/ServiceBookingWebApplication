package in.astrosatyaski.Web.config;

import in.astrosatyaski.Web.filters.JwtFilter;
import in.astrosatyaski.Web.services.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SercurityConfig {

    private final JwtFilter jwtAuthFilter;

    private final AuthenticationProvider authenticationProvider;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth ->
                                auth
                                .requestMatchers("/css/**","/js/**","/about.txt","/favicon.ico","/android-chrome-192x192.png","/android-chrome-512x512.png","/apple-touch-icon.png","/credits.txt","/favicon-16x16.png","/favicon-32x32.png","/robot.txt").permitAll()
                                        .requestMatchers("/","/about","/kundali","/getkundali","/service","/horoscope/**","/success","/failure","/sitemap.xml").permitAll()
                                        .requestMatchers("/login","/dashboard").permitAll()
                                        .requestMatchers("/order/create","/order/payment-callback","/order/receipt").permitAll()
                                        .requestMatchers("/terms-and-conditions","/privacy-policy","shipping-policy","/contact-us","/refund-policy").permitAll()
                                        .requestMatchers("/auth/**").permitAll()
                                .anyRequest().authenticated())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

//    @Bean
//    WebSecurityCustomizer webSecurityCustomizer() {
//        return web ->web.ignoring().requestMatchers("/css/**","/js/**","/about.txt","/favicon.ico","/android-chrome-192x192.png","/android-chrome-512x512.png","/apple-touch-icon.png","/credits.txt","/favicon-16x16.png","/favicon-32x32.png","/robot.txt");
//    }

}
