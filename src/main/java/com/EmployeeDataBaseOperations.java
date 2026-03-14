package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDataBaseOperations {
	@Autowired
	DataBaseConnections db;
	
	@Autowired
	@Qualifier("scannerBean2")
	Scanner sc;
	public void insertDetails() {
		Connection connect=db.mysqlDbConnection();
		System.out.println("Connection established");
		
		
		//Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter employee name:");
		String name=sc.nextLine();
		System.out.println("Enter employee salary");
		double sal=sc.nextDouble();
		System.out.println("Enter employee dept no");
		int deptNo=sc.nextInt();
		
		
		String insert="insert into employeedb.employee_details(name,salary,deptNo) values (?,?,?)";
		
		
		
		try {
			PreparedStatement preparedStatement = connect.prepareStatement(insert);
			
			preparedStatement = connect.prepareStatement(insert);
			preparedStatement.setString(1,name);
			preparedStatement.setDouble(2,sal);
			preparedStatement.setInt(3,deptNo);
			
			int result=preparedStatement.executeUpdate();
			
			if(result!=0) {
				System.out.println("Data inserted successfully!!!");
			}
			else {
				System.out.println("Data inserted un-successfully!!");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void viewAllDetailsofEmployees() {
		
		Connection connect = db.mysqlDbConnection();
		System.out.println("Connection Established");
		
		String select = "Select * from employeedb.employee_details";

		
		try {
			
			PreparedStatement ps=connect.prepareStatement(select);
			
			ResultSet resultSet=ps.executeQuery();
			while(resultSet.next()) {
				System.out.println("Employee name:"+resultSet.getInt("id"));
				System.out.println("Employee salary:"+resultSet.getString("name"));
				System.out.println("Employee mobile no:"+resultSet.getDouble("salary"));
				System.out.println("Employee Dept No:"+resultSet.getInt("deptNo"));
				System.out.println("------------------------------------------");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void getEmployeeDetailsByUsingId() {
		
		Connection connect = db.mysqlDbConnection();
		System.out.println("Connection Established");
		
		System.out.println("Enter the id to find: ");
		int id = sc.nextInt();
		
		String select = "Select * from employeedb.employee_details where id = ?";
		
		
		try {
			
			PreparedStatement ps=connect.prepareStatement(select);
			ps.setInt(1, id);
			ResultSet resultSet=ps.executeQuery();
			while(resultSet.next()) {
				System.out.println("Employee name:"+resultSet.getInt("id"));
				System.out.println("Employee salary:"+resultSet.getString("name"));
				System.out.println("Employee mobile no:"+resultSet.getDouble("salary"));
				System.out.println("Employee Dept No:"+resultSet.getInt("deptNo"));
				System.out.println("------------------------------------------");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void updateSalaryByDeptNo() {
		
		Connection connect = db.mysqlDbConnection();
		System.out.println("Connection Established");
		
		System.out.println("Enter the deptNo to find: ");
		int deptNo = sc.nextInt();
		
		System.out.println("Enter the new salary: ");
		double salary = sc.nextDouble();
		
		String select = "Update employeedb.employee_details set salary = ? where deptNo = ?";
		
		
		try {
			
			PreparedStatement ps=connect.prepareStatement(select);
			ps.setDouble(1, salary);
			ps.setInt(2, deptNo);
			int result=ps.executeUpdate();
			if(result!=0) {
				System.out.println("Data updated.....");
			}
			else {
				System.out.println("Data not updated......");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void deleteDetailByUsingId() {
		
		Connection connect = db.mysqlDbConnection();
		System.out.println("Connection Established");
		
		System.out.println("Enter the id to delete: ");
		int id = sc.nextInt();
		
		String delete = "Delete from employeedb.employee_details where id = ?";
		
		
		try {
			
			PreparedStatement ps=connect.prepareStatement(delete);
			ps.setInt(1, id);
			int result=ps.executeUpdate();
			if(result!=0) {
				System.out.println("Data deleted.....");
			}
			else {
				System.out.println("Data not deleted......");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
