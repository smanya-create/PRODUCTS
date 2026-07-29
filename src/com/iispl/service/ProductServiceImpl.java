package com.iispl.service;

import java.util.List;

import com.iispl.dao.ProductDao;
import com.iispl.dao.ProductDaoImpl;
import com.iispl.model.Product;

public class ProductServiceImpl implements ProductService {
	ProductDao productDao=new ProductDaoImpl();

	@Override
	public List<Product> listAllProducts() {
		// TODO Auto-generated method stub
		return productDao.listAllProducts();
	}

	@Override
	public void saveProduct(Product product) {
		
		productDao.saveProduct(product);
		
	}

	@Override
	public Product getProduct(String productCode) {
		// TODO Auto-generated method stub
		return productDao.getProduct(productCode);
	}

	@Override
	public void deleteProduct(String productCode) {
		// TODO Auto-generated method stub
		productDao.deleteProduct(productCode);
		
	}

	
	

}
