package com.productapp.controller;
import com.productapp.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productapp.mapper.ProductMapper;
import com.productapp.model.ApiUser;
import com.productapp.model.ApiUserRequest;
import com.productapp.service.ApiUserServiceImpl;

@RestController
@RequestMapping("/user-api/v1")

public class ApiUserController {

    private final ProductServiceImpl productServiceImpl;

	@Autowired
	private ApiUserServiceImpl apiUserServiceImpl;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private ProductMapper productMapper;


    ApiUserController(ProductServiceImpl productServiceImpl) {
        this.productServiceImpl = productServiceImpl;
    }

	
	@PostMapping("/apiusers/register")
	ResponseEntity<Void> createUser(@RequestBody ApiUserRequest apiUserRequest){
		
//		get the password and encode the pssword
		
//		String password = apiUserRequest.getPassword();
//		String newPassword = passwordEncoder.encode(password);
	//set it again in userrequest
	//	apiUserRequest.setPassword(newPassword);
		
		apiUserRequest.setPassword(passwordEncoder.encode(apiUserRequest.getPassword()));
		
		ApiUser apiUser = productMapper.toApiUserEnity(apiUserRequest);
		apiUserServiceImpl.createUser(apiUser);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	
	
	
}
