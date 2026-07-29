package com.iispl.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import com.iispl.connectionpool.ConnectionPool;
import com.iispl.model.Product;

public class ProductDaoImpl implements ProductDao {

	@Override
	public List<Product> listAllProducts() {
		// TODO Auto-generated method stub
		List<Product> productList = new ArrayList<Product>();
		Connection connection = null;
		String selectSql = "SELECT * FROM product";
		PreparedStatement preparedStatement = null;
		
		try
		{
			DataSource ds = ConnectionPool.getDataSource();
			connection = ds.getConnection();
			preparedStatement = connection.prepareStatement(selectSql);
			ResultSet resultSet = preparedStatement.executeQuery();
			
			while(resultSet.next()) {
				productList.add(new Product(resultSet.getString(1),resultSet.getString(2),resultSet.getString(3),resultSet.getDate(4).toLocalDate(),resultSet.getDate(5).toLocalDate()));
			}
		}catch(SQLException e) {
			e.printStackTrace();
			
		}
		return productList;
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
		 Product product = null;
		    Connection connection = null;
		    PreparedStatement prepStmt = null;
		    String sql = "SELECT * FROM product WHERE productCode = ?";

		    try {
		        DataSource ds = ConnectionPool.getDataSource();
		        connection = ds.getConnection();

		        prepStmt = connection.prepareStatement(sql);
		        prepStmt.setString(1, productCode);

		        ResultSet resultSet = prepStmt.executeQuery();

		        if (resultSet.next()) {
		            product = new Product(
		                    resultSet.getString(1),
		                    resultSet.getString(2),
		                    resultSet.getString(3),
		                    resultSet.getDate(4).toLocalDate(),
		                    resultSet.getDate(5).toLocalDate());
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return product;
	
	}

	@Override
	public void deleteProduct(String productCode) {
		// TODO Auto-generated method stub
		
		Connection connection = null;
		String selectSql = "DELETE FROM product Where productCode=?";
		PreparedStatement prepStmt = null;
		try {
			DataSource ds = ConnectionPool.getDataSource();
			connection = ds.getConnection();
			prepStmt = connection.prepareStatement(selectSql);
			prepStmt.setString(1, productCode);

			prepStmt.executeUpdate();

			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();

		}

	
	}
	
	
	
	}

	


