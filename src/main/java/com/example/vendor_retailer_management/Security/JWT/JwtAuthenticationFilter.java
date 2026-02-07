package com.example.vendor_retailer_management.Security.JWT;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{
	
	private final UserDetailsService userdetailsservice;
	private final JwtUtil jwtutil;
	
	public JwtAuthenticationFilter(UserDetailsService userdetailsservice, JwtUtil jwtutil) {
		this.userdetailsservice = userdetailsservice;
		this.jwtutil = jwtutil;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
			
			final String authheader = request.getHeader("Authorization");
			
			String token = null;
			String username = null;
			
			if(authheader != null && authheader.startsWith("Bearer ")) {
				token = authheader.substring(7);
				username = jwtutil.extractUsername(token);
			}
			
			if(username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
				
				UserDetails userdetails = userdetailsservice.loadUserByUsername(username);
				
				if(jwtutil.validateToken(token, userdetails.getUsername())) {
					
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userdetails,null,userdetails.getAuthorities());
					
					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					
					SecurityContextHolder.getContext().setAuthentication(authToken);
				
				}
				System.out.println("Token valid = " + jwtutil.validateToken(token, userdetails.getUsername()));
	
			}
			filterChain.doFilter(request, response);
	}
}
