package com.example.testeparaasaulas.APIRelatedStuff.Beans;

import com.example.testeparaasaulas.APIRelatedStuff.Security.JWTFilter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.time.LocalDateTime;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JWTFilter jwtFilter;

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .cors(cors -> {})
            .csrf(csrf -> csrf.disable())
            .exceptionHandling(ex -> ex
                    .authenticationEntryPoint((request, response, authException) -> {
                        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                        response.setContentType("application/json");
                        response.getWriter().write("""
                                {
                                    "status": 401,
                                    "erro": "não autenticado 1",
                                    "mensagem": "%s",
                                    "data": %s
                                }
                                """.formatted(authException.getMessage(), LocalDateTime.now().toString()));
                    })
                    .accessDeniedHandler((request, response, accessDeniedException) -> {
                        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                        response.setContentType("application/json");
                        response.getWriter().write("""
                                {
                                    "status": 403,
                                    "erro": "Acesso Negado 2",
                                    "mensagem": "%s",
                                    "data": %s
                                }
                                """.formatted(accessDeniedException.getMessage(),LocalDateTime.now().toString()));
                    })
            )
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers(
                            "/",
                            "/favicon.ico",
                            "/auth/login",
                            "/auth/register",
                            "/_health",
                            "/FrontEnd/Html/AuthPages/**",
                            "/**/*.html",
                            "/**/*.js",
                            "/**/*.css"
                    ).permitAll()
                    //.anyRequest().permitAll()
                    .anyRequest().authenticated()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);


        //O .addFilterBefore PRECISA estar ligado caso for autenticar
        //Caso você esteja testando via .anyRequest().permitAll() DESLIGUE o .addFilterBefore
        return http.build();

    }
}