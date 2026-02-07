package com.example.vendor_retailer_management.Security.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDTO {
	
	@NotBlank(message = "username cannot be left blank")
	private String username;
	
	@NotBlank(message = "password cannot be left blank")
	private String password;
}
