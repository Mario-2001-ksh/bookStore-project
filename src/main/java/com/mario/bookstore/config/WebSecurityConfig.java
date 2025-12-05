package com.mario.bookstore.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.mario.bookstore.services.UserService;


@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
	private final UserService userService;
	
	public WebSecurityConfig(UserService userService) {
		this.userService = userService;
	}
	
	@Bean
	UserDetailsService userDetailsService() {
		return userService;
	}
	
	@Bean
	BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	 AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService());
		provider.setPasswordEncoder(passwordEncoder());
		return provider;
	}
	
//	@Bean
//    AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
//        AuthenticationManagerBuilder authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
//        authBuilder.userDetailsService(userService)
//                   .passwordEncoder(passwordEncoder());
//        return authBuilder.build();
//    }
	
	@Bean 
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http
				.csrf(AbstractHttpConfigurer :: disable)
				.formLogin(httpForm -> {
					httpForm.loginPage("/login").permitAll();
					httpForm.defaultSuccessUrl("/");
				})
				.authorizeHttpRequests(registry -> {
					registry.requestMatchers("/login", "/register", "/css/**", "/js/**", "/images/**").permitAll();
					registry.requestMatchers("/admin/**").hasRole("ADMIN");
					registry.requestMatchers("/manager/**").hasAnyRole("ADMIN", "MANAGER");
					registry.anyRequest().authenticated();
				})
				.build();
	}
	
}

