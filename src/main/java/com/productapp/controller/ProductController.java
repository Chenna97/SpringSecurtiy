package com.productapp.controller;





import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productapp.model.ProductRequest;
import com.productapp.model.ProductResponse;
import com.productapp.service.IProductService;

import lombok.RequiredArgsConstructor;




@RestController
@RequestMapping("/product-api/v1")
@RequiredArgsConstructor
//"/product-api/v1/admin/
public class ProductController {
	
	private final IProductService productService;
	
	
	
	
	

	@PostMapping("/admin/products")
	ResponseEntity<Void> addProduct( ProductRequest productRequest){
		
		productService.addProduct(productRequest);
		HttpHeaders httpHeaders= new HttpHeaders();
		
		httpHeaders.add("Description", "creating new Product"+productRequest);
		
		return ResponseEntity.status(HttpStatus.CREATED).headers(httpHeaders).build();
	}
	
	@PutMapping("/admin/products")
	ResponseEntity<Void>updateProduct(ProductRequest productRequest){
		
		productService.updateProduct(productRequest);
		
		HttpHeaders httpHeader = new HttpHeaders();
		
		httpHeader.add("Description", "update product "+productRequest);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).headers(httpHeader).build();
		
	}
	
	@DeleteMapping("/admin/products")
	ResponseEntity<Void> deleteProduct(int productId) {
		
productService.deleteProduct(productId) ;
		
		HttpHeaders httpHeader = new HttpHeaders();
		
		httpHeader.add("Description", "delete product "+productId);
		
		return ResponseEntity.status(HttpStatus.ACCEPTED).headers(httpHeader).build();
	}
	
	@GetMapping("/products")
	ResponseEntity<List<ProductResponse>> getAll(){
		List<ProductResponse> productResponses = productService.getAll();
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.add("info", " API to return a list of restaurants");
		httpHeaders.add("description", "Returning a list of restaurants");
		return ResponseEntity.status(HttpStatus.CONTINUE).headers(httpHeaders).body(productResponses);
		
	}
	
}
	