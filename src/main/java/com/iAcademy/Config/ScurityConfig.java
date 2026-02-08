package com.iAcademy.Config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class ScurityConfig {
@Bean
    public SecurityFilterChain SecurityFilterChain (HttpSecurity http) throws Exception {

        return http
                .formLogin(AbstractHttpConfigurer::disable)
            .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(request ->
            request.anyRequest().permitAll())
            .build();
}



@Bean
public PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
}


}
