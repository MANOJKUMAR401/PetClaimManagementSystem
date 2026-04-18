package com.manoj.petcare.security; // idi package declaration

import org.springframework.beans.factory.annotation.Autowired; // dependency injection kosam
import org.springframework.context.annotation.Bean; // bean create cheyadaniki
import org.springframework.context.annotation.Configuration; // configuration class ani mark cheyadaniki
import org.springframework.security.config.annotation.web.builders.HttpSecurity; // security config kosam
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity; // web security enable cheyadaniki
import org.springframework.security.config.http.SessionCreationPolicy; // session policy define cheyadaniki
import org.springframework.security.web.SecurityFilterChain; // filter chain represent chestundi
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter; // default auth filter

// SecurityConfig → Rules book 📘 // security rules define chestundi
// JwtUtil → ID card generator + verifier 🪪 // token create & validate
// JwtFilter → Security guard 🚪 // request ni check chestundi

@Configuration // Spring ki idi configuration class ani cheptundi
@EnableWebSecurity // web security enable chestundi
public class SecurityConfig { // security config class

    @Autowired
    private JwtFilter jwtFilter; // custom JWT filter inject chestunnam

    @Bean // Spring bean create chestundi
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { // Interface

        http.csrf(csrf -> csrf.disable()) // CSRF disable chestunnam (REST APIs lo avasaram ledu)

            .sessionManagement(session -> // session management start
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS) // session use cheyyakunda stateless ga set chestunnam
            )

            .authorizeHttpRequests(auth -> auth // authorization rules define chestunnam
                .requestMatchers("/users/login", "/users").permitAll() // ee APIs public (login & register)
                .requestMatchers("/claims/user/**").hasAnyAuthority("USER", "ADMIN") // user/admin access
                .requestMatchers("/claims/admin/**").hasAuthority("ADMIN") // admin matrame access
                .anyRequest().authenticated() // migata anni APIs authentication kavali
            )

            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class); // JWT filter ni default filter mundu run cheyadam

        return http.build(); // configuration ni build chesi Spring Security ki register chestundi
    }
}

/*
 SecurityConfig:
 CSRF disable chestundi // REST kosam
 session ni stateless ga set chestundi // JWT kosam
 endpoints ki access rules define chestundi // authorization
 JWT filter ni add chestundi // authentication flow

 Flow:
 Login → username/password → JWT generate // first step
 Next requests → JWT token → validate → email extract → authenticate // next steps
*/