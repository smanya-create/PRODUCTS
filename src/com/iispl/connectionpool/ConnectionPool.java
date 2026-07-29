package com.iispl.connectionpool;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

import javax.sql.DataSource;
import com.mchange.v2.c3p0.ComboPooledDataSource;


public class ConnectionPool {
	
	private static ComboPooledDataSource dataSource;
	
	static {
		try {
			dataSource=new ComboPooledDataSource();
			Properties properties=new Properties();
			InputStream inputStream=new FileInputStream("resources/db.properties");
			properties.load(inputStream);
			dataSource.setDriverClass("org.postgresql.Driver");
			dataSource.setJdbcUrl("jdbc:postgresql://db.jevlokgibwlyxhpxjopg.supabase.co:5432/postgres");
			dataSource.setUser("postgres");
			dataSource.setPassword("Imageinfo@123");
			
			dataSource.setInitialPoolSize(5);
			dataSource.setMinPoolSize(5);
			dataSource.setAcquireIncrement(5);
			dataSource.setMaxPoolSize(5);
			
		
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}


	public static DataSource getDataSource() {
		// TODO Auto-generated method stub
		return dataSource;
	}
}

