package com.ecommerce.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.ecommerce.db.DBConnection;
import com.ecommerce.model.product;

public class productDAO {
	 public void addProduct(product p) {
	        try {
	            Connection con = DBConnection.getConnection();
	            String query = "INSERT INTO products(name, price, quantity) VALUES (?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setString(1, p.getName());
	            ps.setDouble(2, p.getPrice());
	            ps.setInt(3, p.getQuantity());

	            ps.executeUpdate();
	            System.out.println("Product Added!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // View
	    public void viewProducts() {
	        try {
	            Connection con = DBConnection.getConnection();
	            Statement st = con.createStatement();

	            ResultSet rs = st.executeQuery("SELECT * FROM products");

	            while (rs.next()) {
	                System.out.println(
	                    rs.getInt("id") + " | " +
	                    rs.getString("name") + " | " +
	                    rs.getDouble("price") + " | " +
	                    rs.getInt("quantity")
	                );
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    // Delete
	    public void deleteProduct(int id) {
	        try {
	            Connection con = DBConnection.getConnection();
	            String query = "DELETE FROM products WHERE id=?";
	            PreparedStatement ps = con.prepareStatement(query);

	            ps.setInt(1, id);
	            ps.executeUpdate();

	            System.out.println("Deleted!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
