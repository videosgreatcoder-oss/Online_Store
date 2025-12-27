package com.ecommerce.dao;

import java.sql.*;

public class DBConnection {
    private static final String URL="jdbc:mysql://localhost:3306/ecommerce_db";
    private static final String USERNAME="root";
    private static final String PASSWORD="root";
    public static Connection getConnection() {
    	Connection con=null;
    	try {
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		con=DriverManager.getConnection(URL,USERNAME,PASSWORD);
    	}catch(ClassNotFoundException | SQLException e) {
    		e.printStackTrace();
    	}
    	return con;
    }
}
