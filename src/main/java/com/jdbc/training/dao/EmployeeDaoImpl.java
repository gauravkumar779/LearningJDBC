package com.jdbc.training.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.jdbc.training.entity.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

	private static Connection conn = null;
	
	static {
		try {
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/test_db","root","Gaurav123@");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	@Override
	public void saveEmp(Employee e) throws SQLException {
		Statement statement = conn.createStatement();
		
		statement.executeUpdate("INSERT INTO EMPLOYEE VALUES(" + e.getId() + ",'" + e.getName() + "','" + e.getGender()+ "'," + e.getSalary() + ")");
		
		System.out.println("EmployeeDaoImpl.saveEmp()");
	}

	@Override
	public void updateEmp(Employee e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteEmp(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void getAllEmp() {
		// TODO Auto-generated method stub
		
	}

}
