package com.productapp.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class ProductRequest {
	
	private String productName;
	private String brand;
	private String category;
	private String price;
	private Integer productId;
	
	

}
