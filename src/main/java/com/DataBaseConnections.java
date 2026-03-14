package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages="com")
@PropertySource("com/application.properties")
public class DataBaseConnections {
	
//	@Value("jdbc:mysql://localhost:3306?")   //---> hardcoded value
	@Value("${mysqlurl}")
	private String url;
	
//	@Value("Dip_5326")
	@Value("${mysqlpassword}")
	private String password;
	
//	@Value("root")
	@Value("${mysqlusername}")
	private String username;
	
//	@Value("com.mysql.cj.jdbc.Driver")
	@Value("${mysqlDriverClass}")
	private String driverClassName;
	
	
	public Connection mysqlDbConnection() {
		Connection connection=null;
		try {
			Class.forName(driverClassName);
			connection=DriverManager.getConnection(url,username,password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return connection;
	}
	
//	public void oracleDbConnection() {
//		try {
//			DriverManager.getConnection("OracleUrl","oracleUser","oraclepassword");
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}

	@Override
	public String toString() {
		return "DataBaseConnections [url=" + url + ", password=" + password + ", username=" + username
				+ ", driverClassName=" + driverClassName + "]";
	}
	
	
}
