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
		
		productService.saveProduct(product);

	}

	private static void listAllProduct() {
		// TODO Auto-generated method stub
	
	}
	private static Product readProduct()
	{
		System.out.println("enter product code");
		String productCode=sc.next();
		System.out.println("enter product name");
		String productName=sc.next();
		System.out.println("enter product description");
		String productDescription=sc.next();
		LocalDate activationDate=LocalDate.now();
		LocalDate expiryDate=LocalDate.now().plusMonths(3);
		return new Product(productCode,productName,productDescription,activationDate,expiryDate);
	}

}
