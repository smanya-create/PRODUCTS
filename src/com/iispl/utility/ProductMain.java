package com.iispl.utility;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.iispl.model.Product;
import com.iispl.service.ProductService;
import com.iispl.service.ProductServiceImpl;
//main class
public class ProductMain {
	//from service get the dao
	private static ProductService productService=new ProductServiceImpl();
	private static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch;
		do {
			System.out.println("1.save product 2.display products 3.get product 4.delete product");
			int choice=sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1:saveProduct(readProduct());
			break;
			case 2:listAllProduct();
			break;
			case 3:System.out.println("enter product code to be retrived");
			getProduct(sc.nextLine());
			break;
			case 4:System.out.println("enter product code to be deleted");
			deleteProduct(sc.nextLine());
			}
			System.out.println("do you want to continue? y/n");
			ch=sc.next().charAt(0);
		}while(ch=='y'||ch=='Y');
		
		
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
		List<Product> productList = productService.listAllProducts();

	    System.out.printf("%-15s %-20s %-35s %-20s %-20s%n",
	            "Product Code",
	            "Product Name",
	            "Product Description",
	            "Activation Date",
	            "Expiry Date");

	    System.out.println("-----------------------------------------------------------------------------------------------");

	    for (Product product : productList) {

	        System.out.printf("%-15s %-20s %-35s %-20s %-20s%n",
	                product.getProductCode(),
	                product.getProductName(),
	                product.getProductDescription(),
	                product.getActivationDate(),
	                product.getExpiryDate());
	    }
	
	

	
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
