package com.cts.JdbcProject;

import java.sql.*;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       String url = "jdbc:h2:mem:testdb"; // In-memory database
    	        String user = "sa";
    	        String password = "";

    	        // Using try-with-resources to ensure the connection closes automatically
    	        try (Connection connection = DriverManager.getConnection(url, user, password)) {
    	            if (connection != null) {
    	                System.out.println("Successfully connected to H2!");
    	            }
    	        } catch (SQLException e) {
    	            e.printStackTrace();
    	        }
    	    }

}
