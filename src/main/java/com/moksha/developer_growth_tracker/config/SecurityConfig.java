package com.moksha.developer_growth_tracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .cors(Customizer.withDefaults())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/**",
                                "/api/dashboard/**",
                                "/api/profile/**",
                                "/api/goals/**",
                                "/api/developer/**",
                                "/api/github/**",
                                "/api/leetcode/**",
                                "/api/codeforces/**",
                                "/api/progress/**",
                                "/api/roadmap/**",
                                "/api/insights/**",
                                "/api/ai/**",
                                "/api/validate/**",
                                "/api/metrics/**",
                                "/health"
                        ).permitAll()

                        .anyRequest()
                        .authenticated()
                )

                .httpBasic(
                        AbstractHttpConfigurer::disable
                )

                .formLogin(
                        AbstractHttpConfigurer::disable
                );

        return http.build();
    }
}