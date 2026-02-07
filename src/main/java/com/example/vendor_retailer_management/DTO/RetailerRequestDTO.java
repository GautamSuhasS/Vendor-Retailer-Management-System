package com.example.vendor_retailer_management.DTO;

import java.util.UUID;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RetailerRequestDTO {
	@NotNull(message = "Id is Mandatory")
	private UUID id;
	
	@NotNull(message = "Name cannot be left blank")
	private String name;
	
	@NotNull(message = "Location cannot be left blank")
	private String location;
}
