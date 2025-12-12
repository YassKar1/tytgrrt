package com.example.eventDkc.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
	
	@Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
	
	@Bean
	public AuthenticationManager 
	authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http, AuthenticationManager authMgr) throws Exception {
		http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
												 .csrf(csrf -> csrf.disable())
												 .authorizeHttpRequests(requests -> requests
												 .requestMatchers(HttpMethod.POST, "/login", "api/auth/login" ,"/api/user/register", "api/role").permitAll()
												 .anyRequest().authenticated())
												 .addFilterBefore(new JWTAuthenticationFilter(authMgr),
												  UsernamePasswordAuthenticationFilter.class)
												 .addFilterBefore(new JWTAuthorizationFilter(),
												  UsernamePasswordAuthenticationFilter.class);
												
		return http.build();
	}
}
