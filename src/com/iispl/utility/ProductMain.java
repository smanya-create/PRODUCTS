package com.iispl.utility;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.iispl.model.Product;
import com.iispl.service.ProductService;
import com.iispl.service.ProductServiceImpl;

public class ProductMain {
	//from service get the dao
	private static ProductService productService=new ProductServiceImpl();
	private static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}

	private static void deleteProduct(String productCode) {
		// TODO Auto-generated method stub
		productService.deleteProduct(productCode);
		
	}

	private static void getProduct(String productCode) {
		// TODO Auto-generated method stub
		productService.getProduct(productCode);
	

	}

	private static void saveProduct(Product product) {
		// TODO Auto-generated method stub
	

	}

	private static void listAllProduct() {
		// TODO Auto-generated method stub
	
	}
	

}
