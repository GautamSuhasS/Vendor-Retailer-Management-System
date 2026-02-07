package com.example.vendor_retailer_management.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.example.vendor_retailer_management.DTO.RetailerResponseDTO;
import com.example.vendor_retailer_management.DTO.VendorRequestDTO;
import com.example.vendor_retailer_management.DTO.VendorResponseDTO;
import com.example.vendor_retailer_management.Repository.VendorRepository;
import com.example.vendor_retailer_management.model.Retailer;
import com.example.vendor_retailer_management.model.Vendor;

@Service
public class VendorService {

	private VendorRepository vendorrepo;
	
	VendorService(VendorRepository vendorrepo){
		this.vendorrepo=vendorrepo;
	}
	
	@Autowired
	private ModelMapper mapper;
	
	public VendorResponseDTO toresponse(Vendor vendor) {
		return mapper.map(vendor,VendorResponseDTO.class);
	}
	
	public Vendor toentity(VendorRequestDTO vendor) {
		return mapper.map(vendor,Vendor.class);
	}
	
	public RetailerResponseDTO toresponse(Retailer retailer) {
		return mapper.map(retailer,RetailerResponseDTO.class);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	public VendorResponseDTO createvendor(VendorRequestDTO vendor) {
		Vendor existing = toentity(vendor);
		vendorrepo.save(existing);
		return toresponse(existing);
	}

	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	public VendorResponseDTO getvendorbyid(UUID id) {
		VendorResponseDTO vendor = toresponse(vendorrepo.findById(id).get());
		return vendor;
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	public VendorResponseDTO updatevendorbyid(UUID id,VendorRequestDTO vendor) {
		Optional<Vendor> existing = vendorrepo.findById(id);
		
		existing.get().setName(vendor.getName());
		existing.get().setEmail(vendor.getEmail());
		existing.get().setContactno(vendor.getContactno());
		vendorrepo.save(existing.get());
		
		return toresponse(existing.get());
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	public Boolean deletevendorbyid(UUID id) {
		Vendor vendor = vendorrepo.findById(id).get();
		if(vendor == null) {
			return false;
		}
		vendorrepo.deleteById(id);
		return true;
	}
	
	@PreAuthorize("hasAnyRole('USER', 'ADMIN')")
	public List<RetailerResponseDTO> getalretailerfromvendorbyid(UUID vendorid){
		
		Optional<Vendor> existing = vendorrepo.findById(vendorid);
		
		if(!existing.isPresent()) {
			return new ArrayList<>();
		}
		
		return existing.get().getRetailers().stream().map(this::toresponse).toList();
	}
	
	
}
