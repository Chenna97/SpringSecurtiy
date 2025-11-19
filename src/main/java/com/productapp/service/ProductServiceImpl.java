package com.productapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.productapp.exception.ProductNotFoundException;
import com.productapp.mapper.ProductMapper;
import com.productapp.model.Product;
import com.productapp.model.ProductRequest;
import com.productapp.model.ProductResponse;
import com.productapp.repository.IProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {
	
	private final IProductRepository productRepository;
	
	private final  ProductMapper productMapper;

	@Override
	public void addProduct(ProductRequest productRequest) {
		
		Product product= productMapper.toProductEnity(productRequest);
		
		productRepository.save(product);
		
	}

	@Override
	public void updateProduct(ProductRequest productRequest) {
		
		Product product= productMapper.toProductEnity(productRequest);
		productRepository.save(product);
	}

	@Override
	public void deleteProduct(int productId) {
		
		productRepository.deleteById(productId);
	}

	@Override
	public List<ProductResponse> getAll() {
		
		
		
		return productRepository.findAll().stream().map(product->productMapper.toProductRespone(product)).toList();
	}

	@Override
	@Transactional
	public ProductResponse getById(int productId) {
		// TODO Auto-generated method stub
		
		Product product = productRepository.findById(productId).orElseThrow(()->new ProductNotFoundException("invalid id"));
		return productMapper.toProductRespone(product);
	}
	
	
	

}
