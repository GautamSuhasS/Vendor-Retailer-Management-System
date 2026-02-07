package com.example.vendor_retailer_management.DTO;

import java.util.List;

import com.example.vendor_retailer_management.model.Retailer;

import lombok.Data;

@Data
public class VendorResponseDTO {
	
	private String name;
	private String email;
	private Long contactno;
	private List<Retailer> retailer;
}
