package com.example.vendor_retailer_management.Security.Service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.vendor_retailer_management.Security.Model.User;
import com.example.vendor_retailer_management.Security.Repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	private UserRepository userrepo;
	
	public CustomUserDetailsService(UserRepository userrepo) {
		this.userrepo = userrepo;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User user = userrepo.findByUsername(username).orElseThrow(() ->  new UsernameNotFoundException("User Not Found: "+username));
		
		return new CustomUserDetails(user);
	}
}
