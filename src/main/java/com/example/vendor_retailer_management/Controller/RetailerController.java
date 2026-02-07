package com.example.vendor_retailer_management.Controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.vendor_retailer_management.DTO.RetailerRequestDTO;
import com.example.vendor_retailer_management.DTO.RetailerResponseDTO;
import com.example.vendor_retailer_management.Service.RetailerService;

@RestController
@RequestMapping("/retailer")
public class RetailerController {
	
	private RetailerService retailerservice;
	
	public RetailerController(RetailerService retailerservice) {
		this.retailerservice = retailerservice;
	}
	
	@PostMapping
	public RetailerResponseDTO createretailer(@RequestBody RetailerRequestDTO retailer) {
		return retailerservice.createretailer(retailer);
	}
	
	@GetMapping("/{id}")
	public RetailerResponseDTO getretailerbyid(@PathVariable UUID id) {
		return retailerservice.getretailerbyid(id);
	}
	
	@PutMapping("/{id}")
	public RetailerResponseDTO updateretailerbyid(@PathVariable UUID id,@RequestBody RetailerRequestDTO retailer) {
		
		RetailerResponseDTO existing = retailerservice.getretailerbyid(id);
		if(existing == null) {
			return null;
		}
		
		return retailerservice.updateretailerbyid(id, retailer);
	}
	
	@PutMapping("/{vendorid}/vendor/{retailerid}")
	public ResponseEntity<RetailerResponseDTO> assignvendortoretailerbyid(@PathVariable UUID vendorid,@PathVariable UUID retailerid){
		
		RetailerResponseDTO updated = retailerservice.assignretailertovendor(retailerid, vendorid);
		
		if(updated == null) {
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok(updated);
		
	}
}
