package com.example.vendor_retailer_management.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.vendor_retailer_management.Security.Exception.JwtAccessDeniedHandler;
import com.example.vendor_retailer_management.Security.Exception.JwtAuthenticationEntryPoint;
import com.example.vendor_retailer_management.Security.JWT.JwtAuthenticationFilter;
import com.example.vendor_retailer_management.Security.JWT.JwtUtil;
import com.example.vendor_retailer_management.Security.Service.CustomUserDetailsService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {
	
	private final CustomUserDetailsService userDetailsService;
	private final JwtAuthenticationEntryPoint jwtauthenticationentrypoint;
	private final JwtAccessDeniedHandler jwtaccessdeniedhandler;
	private final JwtUtil jwtutil;
	
	public SecurityConfig(CustomUserDetailsService userDetailsService,JwtAuthenticationEntryPoint jwtauthenticationentrypoint,JwtAccessDeniedHandler jwtaccessdeniedhandler, JwtUtil jwtutil) {
	        this.userDetailsService = userDetailsService;
	        this.jwtauthenticationentrypoint = jwtauthenticationentrypoint;
	        this.jwtaccessdeniedhandler = jwtaccessdeniedhandler;
	        this.jwtutil = jwtutil;
	}

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    	
    	
        JwtAuthenticationFilter jwtfiler = new JwtAuthenticationFilter(userDetailsService,jwtutil);
        
    	
    	http
        
            .csrf(csrf -> csrf.disable())
            
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
          
            .authorizeHttpRequests(auth -> auth

            	
            	    .requestMatchers("/auth/**").permitAll()

            	 
            	    .requestMatchers(
            	        HttpMethod.POST, "/vendor/**"
            	    ).hasRole("ADMIN")

            	    .requestMatchers(
            	        HttpMethod.PUT, "/vendor/**"
            	    ).hasRole("ADMIN")

            	    .requestMatchers(
            	        HttpMethod.DELETE, "/vendor/**"
            	    ).hasRole("ADMIN")

            	    .requestMatchers(
            	        HttpMethod.POST, "/retailer/**"
            	    ).hasRole("ADMIN")

            	  
            	    .requestMatchers(
            	        HttpMethod.GET, "/vendor/**", "/retailer/**"
            	    ).hasAnyRole("USER", "ADMIN")

            
            	    .anyRequest().authenticated()
            	)

            
           
            .httpBasic(httpbasic -> httpbasic.disable())
            
            .exceptionHandling(ex -> ex
                    .authenticationEntryPoint(jwtauthenticationentrypoint)
                    .accessDeniedHandler(jwtaccessdeniedhandler)
                )
            
            .addFilterBefore(jwtfiler, UsernamePasswordAuthenticationFilter.class);
     
        return http.build();
    }
    
    @Bean
    public PasswordEncoder passwordencoder() {
    	return new BCryptPasswordEncoder();
    }
    
    @Bean
    public AuthenticationManager authenticationmanager(AuthenticationConfiguration configuration) throws Exception{
    	return configuration.getAuthenticationManager();
    }
}
