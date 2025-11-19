package com.productapp.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//import org.springframework.security.provisioning.UserDetailsManager;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class ApiUser implements UserDetails {
	
	@Column(unique = true)
	private String username;
	@Id
	@GeneratedValue
	private Integer userId;
	private String password;
	@ElementCollection(fetch=FetchType.EAGER)
	@CollectionTable(name="apiuser_roles")
	private List<String> roles;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
//		List<GrantedAuthority> authorities =new  ArrayList<>();
//		for(String role : roles) {
//			System.out.println(role);
//			GrantedAuthority gAuthoroty = new SimpleGrantedAuthority(role);
//			authorities.add(gAuthoroty);
//			
//		}
//		return authorities;
		
		//using streams
				//convert roles to stream
				List<SimpleGrantedAuthority> authorities = 
					  roles.stream()
				      //convert each role to GA object
				      .map(role-> new SimpleGrantedAuthority(role))
				      .toList();
				
				return authorities;
	}

	

	
	
	

}
