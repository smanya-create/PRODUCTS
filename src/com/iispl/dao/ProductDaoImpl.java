package com.iispl.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.iispl.connectionpool.ConnectionPool;
import com.iispl.model.Product;

public class ProductDaoImpl implements ProductDao {

	@Override
	public List<Product> listAllProducts() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void saveProduct(Product product) {
		
		Connection connection=null;
		String insertSQL="insert into product values (?, ?, ?, ?, ?);";
		PreparedStatement prepstmt=null;
		try
		{
			DataSource ds=ConnectionPool.getDataSource();
			connection=ds.getConnection();
			prepstmt=connection.prepareStatement(insertSQL);
			prepstmt.setString(1,product.getProductCode());
			prepstmt.setString(2,product.getProductName());
			prepstmt.setString(3,product.getProductDescription());
			prepstmt.setDate(4,Date.valueOf(product.getActivationDate()));
			prepstmt.setDate(5,Date.valueOf(product.getExpiryDate()));
			prepstmt.executeUpdate();
			System.out.println("successfully inserted");
			
			connection.close();
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
	}

	@Override
	public Product getProduct(String productCode) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteProduct(String productCode) {
		// TODO Auto-generated method stub
		
	}
	
	
	
	}

	


