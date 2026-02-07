package com.example.vendor_retailer_management.Service;

import java.util.Optional;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.vendor_retailer_management.DTO.RetailerRequestDTO;
import com.example.vendor_retailer_management.DTO.RetailerResponseDTO;
import com.example.vendor_retailer_management.Repository.RetailerRepository;
import com.example.vendor_retailer_management.Repository.VendorRepository;
import com.example.vendor_retailer_management.model.Retailer;
import com.example.vendor_retailer_management.model.Vendor;

@Service
public class RetailerService {
	private RetailerRepository retailerrepo;
	private VendorRepository vendorrepo;
	
	RetailerService(RetailerRepository retailerrepo,VendorRepository vendorrepo){
		this.retailerrepo=retailerrepo;
		this.vendorrepo=vendorrepo;
	}
	
	@Autowired
	private ModelMapper mapper;

	public RetailerResponseDTO toresponse(Retailer retailer) {
		return mapper.map(retailer,RetailerResponseDTO.class);
	}
	
	public Retailer toentity(RetailerRequestDTO retailer) {
		return mapper.map(retailer, Retailer.class);
	}

	public RetailerResponseDTO createretailer(RetailerRequestDTO retailer) {
		Retailer existing = toentity(retailer);
		retailerrepo.save(existing);
		return toresponse(existing);
	}
	
	public RetailerResponseDTO getretailerbyid(UUID id) {
		RetailerResponseDTO retailer = toresponse(retailerrepo.findById(id).get());
		return retailer;
	}
	
	public RetailerResponseDTO updateretailerbyid(UUID id, RetailerRequestDTO retailer) {
		Optional<Retailer> existing = retailerrepo.findById(id);
		
		existing.get().setName(retailer.getName());
		existing.get().setLocation(retailer.getLocation());
		retailerrepo.save(existing.get());
		
		return toresponse(existing.get());
	}
	
	public Boolean deleteretailerbyid(UUID id) {
		Retailer retailer = retailerrepo.findById(id).get();
		if(retailer == null) {
			return false;
		}
		retailerrepo.deleteById(id);
		return true;
	}
	
	
	public RetailerResponseDTO assignretailertovendor(UUID Retailerid,UUID Vendorid) {
		
		Optional<Retailer> retailer = retailerrepo.findById(Retailerid);
		Optional<Vendor> vendor = vendorrepo.findById(Vendorid);
		
		if(!retailer.isPresent() && !vendor.isPresent()) {
			return null;
		}
		
		Retailer retail = retailer.get();
		Vendor vend = vendor.get();
		
		retail.setVendor(vend);
		
		return toresponse(retailerrepo.save(retail));
	}

}
