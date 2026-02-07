package com.example.vendor_retailer_management.Security.Service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.vendor_retailer_management.Security.DTO.RegisterRequestDTO;
import com.example.vendor_retailer_management.Security.Model.User;
import com.example.vendor_retailer_management.Security.Repository.UserRepository;

@Service
public class AuthService {
	
	private final UserRepository userrepo;
	
	private final PasswordEncoder passwordencoder;
	
	public AuthService(UserRepository userrepo,PasswordEncoder passwordencoder) {
		this.passwordencoder = passwordencoder;
		this.userrepo = userrepo;
	}
	
	public String register(RegisterRequestDTO reg) {
		
		if(userrepo.findByUsername(reg.getUsername()).isPresent()) {
			throw new RuntimeException("Username already Exist");
		}
		
		User user = new User();
		user.setUsername(reg.getUsername());
		user.setPassword(passwordencoder.encode(reg.getPassword()));
		user.setRole(reg.getRole());
		user.setEnabled(true);
		
		userrepo.save(user);
		
		return "User Registered Sucessfully";
	}
}
