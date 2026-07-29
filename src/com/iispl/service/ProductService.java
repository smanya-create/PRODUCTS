package com.iispl.service;

import java.util.List;

import com.iispl.model.Product;

public interface ProductService {
	public List<Product> listAllProducts();
	public void saveProduct(Product product);
	public Product getProduct(String productCode);
	public void deleteProduct(String productCode);

}
