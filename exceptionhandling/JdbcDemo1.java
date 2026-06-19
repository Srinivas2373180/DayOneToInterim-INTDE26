package com.cts.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcDemo1 {

	public static void main(String[] args) throws ClassNotFoundException {

try
{

/*
    // Load MySQL JDBC driver
    Class.forName("com.mysql.cj.jdbc.Driver");

    // Establish connection
  Connection  con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/mydb", "root", "root");
*/

    Class.forName("org.h2.Driver");

	
  // Establish connection
 Connection  con = DriverManager.getConnection(
       "jdbc:h2:mem:testdb", "sa", "sa");
 
  
  Statement stm=con.createStatement();
  stm.executeUpdate("");
}
catch(SQLException e)
{
	
}
	
	}

}
