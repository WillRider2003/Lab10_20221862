package org.example.labgitcsfinal.security;

import org.springframework.context.annotation.Bean;

@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

    http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
    http.csrf().disable();
    http.httpBasic();

    http.authorizeHttpRequests()
            .requestMatchers("/api/persona").authenticated()
            .anyRequest().permitAll();

    return http.build();
}
