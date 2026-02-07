package com.example.vendor_retailer_management.DTO;

import java.util.UUID;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VendorRequestDTO {
	
	@NotNull(message = "Id is Mandatory")
	private UUID id;
	
	@NotNull(message = "Name cannot be left blank")
	private String name;
	
	@NotNull(message = "Contact Number cannot be left blank")
	@Min(value = 9,message = "Phone Number should be 10 digits")
	@Max(value = 11,message = "Phone Number should be 10 digits")
	private Long contactno;
	
	@NotNull(message = "Email cannot be left blank")
	private String email;
	
	
}
