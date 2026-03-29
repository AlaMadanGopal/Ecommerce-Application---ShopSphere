package com.ecommerce.backend.config;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ecommerce.backend.filter.JwtFilter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@Configuration
public class SecurityConfig {
     @Autowired
    private JwtFilter jwtFilter;
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.cors(cors -> {}).csrf(csrf -> csrf.disable()) // DISABLE CSRF for REST APIs
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/auth/**").permitAll() 
            // open login/register
            .anyRequest().authenticated()
        )
        .httpBasic(httpBasic -> httpBasic.disable()); // disable browser popup

    http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

    return http.build();
    }
}
