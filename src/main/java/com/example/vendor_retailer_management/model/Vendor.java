package com.example.vendor_retailer_management.model;

import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Vendor")
public class Vendor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(nullable = false)
	private String name;
	
	@Column(nullable = false)
	private String email;
	
	@Column(nullable= false)
	private Long contactno;
	
	@OneToMany(mappedBy = "vendor")
	@JsonIgnore
	private List<Retailer> retailers;
	
}
