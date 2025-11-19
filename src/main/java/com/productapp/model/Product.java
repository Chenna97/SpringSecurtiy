package com.productapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity

public class Product {
	
	private String productName;
	private String brand;
	private String category;
	private String price;
	@Id
	@GeneratedValue(generator = "prod_gen",strategy = GenerationType.AUTO)
	@SequenceGenerator(name = "prod_gen",schema = "Prod_seq",initialValue = 10,allocationSize = 1)
	private Integer productId;
	
	

}
