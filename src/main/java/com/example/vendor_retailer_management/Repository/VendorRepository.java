package com.example.vendor_retailer_management.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.vendor_retailer_management.model.Vendor;

@Repository
public interface VendorRepository extends JpaRepository<Vendor,UUID>{

}
