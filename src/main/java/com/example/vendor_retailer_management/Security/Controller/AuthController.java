package com.example.vendor_retailer_management.Security.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.vendor_retailer_management.Security.DTO.LoginRequestDTO;
import com.example.vendor_retailer_management.Security.DTO.RegisterRequestDTO;
import com.example.vendor_retailer_management.Security.JWT.JwtUtil;
import com.example.vendor_retailer_management.Security.Service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@Validated
public class AuthController {

	private final AuthService authservice;
	
	private final AuthenticationManager authmanager;
	
	private final JwtUtil jwtUtil;

	
	public AuthController(AuthService authservice,AuthenticationManager authmanager,JwtUtil jwtUtil) {
		this.authservice = authservice;
		this.authmanager = authmanager;
		this.jwtUtil = jwtUtil;
		}
	
	@PostMapping("/register")
	public ResponseEntity<String> reguser(@Valid @RequestBody RegisterRequestDTO reg){
		
		String message = authservice.register(reg);
		
		return ResponseEntity.ok(message);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@Valid @RequestBody LoginRequestDTO request) {

	    Authentication authentication =
	            authmanager.authenticate(
	                    new UsernamePasswordAuthenticationToken(
	                            request.getUsername(),
	                            request.getPassword()
	                    )
	            );


	    String role = authentication.getAuthorities()
	            .iterator()
	            .next()
	            .getAuthority()
	            .replace("ROLE_", "");

	    String token = jwtUtil.generateToken(
	            authentication.getName(),
	            role
	    );

	    return ResponseEntity.ok(token);
	}

}
