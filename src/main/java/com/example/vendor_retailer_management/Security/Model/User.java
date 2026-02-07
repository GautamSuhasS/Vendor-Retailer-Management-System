package com.example.vendor_retailer_management.Security.Model;

import java.util.UUID;

import jakarta.persistence.*;

import lombok.*;

@Data
@Entity
@Table(name="Users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(nullable = false,unique = true)
	private String username;
	
	@Column(nullable = false)
	private String password;
	
	@Column(nullable = false)
	private String role;
	
	@Column(nullable = false)
	private Boolean enabled;
	
}
