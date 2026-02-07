package com.example.vendor_retailer_management.Security.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequestDTO {
	
	@NotBlank(message="username cannot be blank")
	private String username;
	
	@NotBlank(message = "password cannot be blank")
	private String password;
	
	@NotBlank(message = "role cannot be blank")
	private String role;
}
