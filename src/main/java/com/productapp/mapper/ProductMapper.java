package com.productapp.mapper;



import org.modelmapper.ModelMapper;

import org.springframework.stereotype.Component;

import com.productapp.model.ApiUser;
import com.productapp.model.ApiUserRequest;
import com.productapp.model.ApiUserResponse;
import com.productapp.model.Product;
import com.productapp.model.ProductRequest;
import com.productapp.model.ProductResponse;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProductMapper {

	private final ModelMapper mapper;
	
	// controller to entity (request->entity)
	public Product toProductEnity(ProductRequest productRequest) {
		
		return mapper.map(productRequest, Product.class);
		
	}
public ApiUser toApiUserEnity(ApiUserRequest apiUserRequest) {
		
		return mapper.map(apiUserRequest, ApiUser.class);
		
	}
	
	// service back to controller (entity->response)
	
	public ProductResponse toProductRespone(Product product) {
		return mapper.map(product,ProductResponse.class );
	}
	
	public ApiUserResponse toApiUserResponse(ApiUser apiUser) {
		return mapper.map(apiUser,ApiUserResponse.class );
	}
	
	
}
