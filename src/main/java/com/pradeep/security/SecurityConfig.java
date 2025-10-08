package com.pradeep.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.pradeep.service.CustomUserDetailsService;

@Configuration
@EnableMethodSecurity // allows @PreAuthorize annotations

public class SecurityConfig {

	private final CustomUserDetailsService userDetailsService;
	private final JwtFilter jwtFilter;

	public SecurityConfig(CustomUserDetailsService userDetailsService, JwtFilter jwtFilter) {
		this.userDetailsService = userDetailsService;
		this.jwtFilter = jwtFilter;
	}

	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // disable CSRF for APIs
            .authorizeHttpRequests(auth -> auth
                // Public endpoints
                .requestMatchers("/auth/**").permitAll()

                // Jobs endpoints
                .requestMatchers(HttpMethod.GET, "/jobs/**").hasAnyAuthority("CANDIDATE", "RECRUITER")
                .requestMatchers(HttpMethod.POST, "/jobs/**").hasAuthority("RECRUITER")
                .requestMatchers(HttpMethod.PUT, "/jobs/**").hasAuthority("RECRUITER")
                .requestMatchers(HttpMethod.DELETE, "/jobs/**").hasAuthority("RECRUITER")

                // Applications endpoints
                .requestMatchers("/applications/apply/**").hasAuthority("CANDIDATE")
                .requestMatchers("/applications/user/**").hasAuthority("CANDIDATE")
                .requestMatchers("/applications/job/**").hasAuthority("RECRUITER")

                // Everything else requires authentication
                .anyRequest().authenticated()
            );

        // Add JWT filter before UsernamePasswordAuthenticationFilter
        http.addFilterBefore(jwtFilter, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

	@Bean
	public AuthenticationManager authManager(HttpSecurity http) throws Exception {
		return http.getSharedObject(AuthenticationManagerBuilder.class).userDetailsService(userDetailsService)
				.passwordEncoder(passwordEncoder()).and().build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
