package com.example.vendor_retailer_management.DTO;

import com.example.vendor_retailer_management.model.Vendor;

import lombok.Data;

@Data
public class RetailerResponseDTO {
	
	private String name;
	
	private String location;
	
	private Vendor vendor;
	
}
