package com.jdbc.training;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.training.dao.EmployeeDao;
import com.jdbc.training.dao.EmployeeDaoImpl;
import com.jdbc.training.entity.Employee;

public class Main {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub

		EmployeeDao edao = new EmployeeDaoImpl();
		
		Employee shiv = new Employee(5,"Ankit Pal", "N/A",50000);
		
//		edao.saveEmp(shiv);
		
		edao.updateEmp(shiv);
		
		
//		
//		try {
//			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/test_db","root","Gaurav123@");
//			
//			Statement st = conn.createStatement();
//			
//			st.executeUpdate("insert into employee(id,name,gender,salary) values(2,'Krish','Male',50000) ");
//			
//			System.out.println("Transaction Successfully submitted......");
//			
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//	}
//
//	private static void saveEmp(Employee shiv) {
//		// TODO Auto-generated method stub
//		
	}

}
