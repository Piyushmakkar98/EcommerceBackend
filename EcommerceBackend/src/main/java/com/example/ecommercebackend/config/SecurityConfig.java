package com.example.ecommercebackend.config;

import com.example.ecommercebackend.security.JwtFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http

            .csrf(csrf -> csrf.disable()) // disable CSRF
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // stateless
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/","/signup", "/login", "/logout").permitAll() // public
                .requestMatchers("/css/**").permitAll()
                .requestMatchers("/updateUser").hasRole("ADMIN")
                .requestMatchers("/getAllUsers").hasRole("ADMIN")
                .requestMatchers("/products/add").hasRole("ADMIN")
                .requestMatchers("/products/update/**").hasRole("ADMIN")
                .anyRequest().authenticated() // all else protected
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
