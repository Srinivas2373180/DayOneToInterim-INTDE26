package com.cts.config;

import org.springframework.context.annotation.Bean;


import org.springframework.security.config.Customizer;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@EnableWebSecurity

public class SecurityConfig {


	    @Bean
	    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
	        // Build regular user with encrypted password
	        UserDetails user = User.withUsername("user")
	                .password(passwordEncoder.encode("userpass"))
	                .roles("USER")
	                .build();

	        // Build admin user with encrypted password
	        UserDetails admin = User.withUsername("admin")
	                .password(passwordEncoder.encode("adminpass"))
	                .roles("ADMIN")
	                .build();

	        return new InMemoryUserDetailsManager(user, admin);
	    }

	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf(csrf -> csrf.disable()) // Only disable if building stateless/REST APIs
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/api/public/**").permitAll() // Open endpoints
	                .requestMatchers("/api/admin/**").hasRole("ADMIN") // Role-restricted paths
	                .anyRequest().authenticated() // All other requests require login
	            )
	            .formLogin(Customizer.withDefaults()) // Enables default web form login
	            .httpBasic(Customizer.withDefaults()); // Enables API basic authentication

	        return http.build();
	    }


		  @Bean
		    public PasswordEncoder passwordEncoder() {
		        return new BCryptPasswordEncoder();
		    }

}
