package com.Oauth.OAuthen2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;



    @Configuration
    public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

            http
                    .authorizeHttpRequests(auth -> auth
                            .anyRequest().authenticated()   // 🔥 EVERY request needs login
                    )
                    .oauth2Login(Customizer.withDefaults());  // Enable Google login

            return http.build();
        }
    }
