package com.ecommerce.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ecommerce.model.Category;
public class CategoryDAO {
    public boolean addCategory(Category category) {
    String sql="Insert into categories(category_name) values (?)";	
    	try(Connection conn=DBConnection.getConnection()){
    		PreparedStatement pst=conn.prepareStatement(sql);
    		pst.setString(1,category.getCategoryName());
    		return pst.executeUpdate()>0;
    	}catch(SQLException e) {
    		e.printStackTrace();
    		return false;
    	}
    }
    public List<Category> getAllCategories(){
      List<Category> categories=new ArrayList<>();
      String sql = "SELECT * FROM categories ORDER BY category_name";

      try(Connection conn=DBConnection.getConnection()){
  		PreparedStatement pst=conn.prepareStatement(sql);
  		ResultSet rs=pst.executeQuery();
  		while(rs.next()) {
  			Category category=new Category();
  			category.setCategoryId(rs.getInt("category_id"));
  			 category.setCategoryName(rs.getString("category_name"));
  			categories.add(category);
  		}
  	  }catch(SQLException e) {
  		e.printStackTrace();
  	   } 
      return categories;
    }
}
