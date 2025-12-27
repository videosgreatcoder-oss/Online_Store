package com.ecommerce.dao;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {
    public boolean validateAdmin(String username,String password) {
    	String sql="select *from shop_owner where email=? and password=?";
    	System.out.println(username+" "+password);
    	try(Connection conn=DBConnection.getConnection()){
    		PreparedStatement pst=conn.prepareStatement(sql);
    		pst.setString(1,username);
    		pst.setString(2,password);
    		ResultSet rs=pst.executeQuery();
    		return rs.next();
    	}catch(SQLException e) {
    		e.printStackTrace();
    		return false;
    	}
    }
    public int getTotalOrders() {
    	String sql="select count(*) from orders";
    	try(Connection conn=DBConnection.getConnection()){
    		Statement  st=conn.createStatement();
    		ResultSet rs=st.executeQuery(sql);
    		if(rs.next()) {
    			return rs.getInt(1);
    		}
    	}catch(SQLException e) {
    		e.printStackTrace();
    	}
    	return 0;
    }
    public int getDeliveredOrders() {
    	String sql="select count(*) from orders where status='delivered'";
    	try(Connection conn=DBConnection.getConnection()){
    		Statement  st=conn.createStatement();
    		ResultSet rs=st.executeQuery(sql);
    		if(rs.next()) {
    			return rs.getInt(1);
    		}
    	}catch(SQLException e) {
    		e.printStackTrace();
    	}
    	return 0;
    }
    public double getTotalRevenue() {
    	String sql="select sum(total_amount) from orders where status='delivered'";
    	try(Connection conn=DBConnection.getConnection()){
    		Statement  st=conn.createStatement();
    		ResultSet rs=st.executeQuery(sql);
    		if(rs.next()) {
    			return rs.getDouble(1);
    		}
    	}catch(SQLException e) {
    		e.printStackTrace();
    	}
    	return 0.0;
    }
    
    
}
