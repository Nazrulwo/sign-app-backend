package sc.se.softcodesign.config;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import sc.se.softcodesign.authentication.HmacAuthUtil;
import sc.se.softcodesign.authentication.JsonWebTokenAuthFilter;

import java.net.MalformedURLException;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Value("${azure.audience.softcode-ad}")
    private String audienceAd;

    @Value("${azure.validation.url}")
    private String azureValidationUrl;

    @Value("${hmac.shared.secret}")
    private String sharedSecret;

    @Value("${hmac.token.expiry:180}")
    private int tokenExpirySeconds;

    @Value("${spring.profiles.active}")
    private String springProfilesActive;

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public JsonWebTokenAuthFilter jsonWebTokenAuthFilter() throws MalformedURLException {
        return new JsonWebTokenAuthFilter(audienceAd, azureValidationUrl, hmacAuthUtil(), springProfilesActive);
    }

    @Bean
    public HmacAuthUtil hmacAuthUtil() {
        return new HmacAuthUtil(sharedSecret, tokenExpirySeconds);
    }


    @Bean
    protected SecurityFilterChain filterChain(
            HttpSecurity http, AuthenticationConfiguration authenticationConfiguration)
            throws Exception {

        http.csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(
                        session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(
                        auth ->
                                auth
                                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                                        .requestMatchers(
                                                "/swagger-ui.html",
                                                "/swagger-ui/**",
                                                "/swagger-resources/**",
                                                "/configuration/**",
                                                "/v3/api-docs/**",
                                                "/actuator/health/**")
                                        .permitAll()
                                        .anyRequest()
                                        .authenticated())
                .addFilterBefore(
                        jsonWebTokenAuthFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
