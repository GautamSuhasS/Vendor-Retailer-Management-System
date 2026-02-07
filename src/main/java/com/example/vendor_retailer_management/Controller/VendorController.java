package com.example.vendor_retailer_management.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.*;

import com.example.vendor_retailer_management.DTO.RetailerResponseDTO;
import com.example.vendor_retailer_management.DTO.VendorRequestDTO;
import com.example.vendor_retailer_management.DTO.VendorResponseDTO;
import com.example.vendor_retailer_management.Service.VendorService;

@RestController
@RequestMapping("/vendor")
public class VendorController {
	
	private VendorService vendorservice;
	
	public VendorController(VendorService vendorservice) {
		this.vendorservice = vendorservice;
	}
	
	@PostMapping
	public VendorResponseDTO createvendor(@RequestBody VendorRequestDTO vendor) {
		return vendorservice.createvendor(vendor);
	}
	
	@GetMapping("/{id}")
	public VendorResponseDTO getvendorbyid(@PathVariable UUID id) {
		VendorResponseDTO existing = vendorservice.getvendorbyid(id);
		if(existing == null) {
			return null;
		}
		return existing;
	}
	
	@PutMapping("/{id}")
	public VendorResponseDTO updatevendorbyid(@PathVariable UUID id, @RequestBody VendorRequestDTO vendor) {
		VendorResponseDTO existing = vendorservice.getvendorbyid(id);
		if(existing == null) {
			return null;
		}
		return vendorservice.updatevendorbyid(id, vendor);
	}
	
	@GetMapping("/{id}/retailers")
	public List<RetailerResponseDTO> getallretailerfromvendorbyid(@PathVariable UUID id){
		return vendorservice.getalretailerfromvendorbyid(id);
	}
	
	@DeleteMapping("/{id}")
	public Boolean deletevendorbyid(@PathVariable UUID id) {
		return vendorservice.deletevendorbyid(id);
	}
		
}
