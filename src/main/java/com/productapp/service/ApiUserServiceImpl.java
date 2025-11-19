package com.productapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.stereotype.Service;

import com.productapp.model.ApiUser;
import com.productapp.repository.IApiUserRepository;

@Service
public class ApiUserServiceImpl implements UserDetailsManager {
	
	@Autowired
	private IApiUserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		ApiUser apiUser = userRepository.findByUsername(username);
		if(apiUser==null) {
			throw new UsernameNotFoundException("invalid username");
			
		}
		UserDetails userDetails= apiUser;
		return userDetails;
	}

	@Override
	public void createUser(UserDetails user) {
		// TODO Auto-generated method stub
		
		ApiUser apiUser =(ApiUser)user;
		userRepository.save(apiUser);
		
	}

	@Override
	public void updateUser(UserDetails user) {
		// TODO Auto-generated method stub
		ApiUser apiUser= (ApiUser) user;
		userRepository.save(apiUser);
	}

	@Override
	public void deleteUser(String username) {
		// TODO Auto-generated method stub
		ApiUser apiUser= userRepository.findByUsername(username);
		userRepository.delete(apiUser);
		
		
	}

	@Override
	public void changePassword(String oldPassword, String newPassword) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean userExists(String username) {
		// TODO Auto-generated method stub
		return false;
	}

}
