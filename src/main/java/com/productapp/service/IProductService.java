package com.productapp.service;

import java.util.List;

import com.productapp.model.ProductRequest;
import com.productapp.model.ProductResponse;

public interface IProductService {
	
	void addProduct( ProductRequest productRequest);
	void updateProduct(ProductRequest productRequest);
	void deleteProduct(int productId);
	List<ProductResponse> getAll();
	ProductResponse getById(int productId);	

}
