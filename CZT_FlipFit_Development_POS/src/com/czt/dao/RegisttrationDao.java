/**
 * 
 */
package com.czt.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.czt.bean.User;
import com.czt.constants.SQLConstants;
import com.czt.utils.DBUtils;

/**
 * 
 */
public class RegisttrationDao {
	 Connection conn =null;

	// CREATE Operation: Insert a new student
	public boolean regCustomer(String firstName, String lastName, String email, String mobileNumber, String address)
			throws SQLException {
			
		try {
			conn = DBUtils.getConnection();
			PreparedStatement pstmt = conn.prepareStatement(SQLConstants.SQL_REGISTRATION);

			pstmt.setString(1, firstName);
			pstmt.setString(2, lastName);
			pstmt.setString(3, email);
			pstmt.setString(4, mobileNumber);
			pstmt.setString(5, address);
			int rowsAffected = pstmt.executeUpdate();
			System.out.println(rowsAffected + " row(s) inserted.");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return true;

	}

	// READ Operation: Retrieve all students
	public  void readCustomers() {
        String sql = "SELECT * FROM registrationdb";
        
        try {
        	conn = DBUtils.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql); 
            while (rs.next()) {
                System.out.println("firstName: " + rs.getString("firstName") +
                                   ", lastName: " + rs.getString("lastName") +
                                   ", email: " + rs.getString("email") +
                                   ", mobileNumber: " + rs.getString("mobileNumber") +
                                   ", address: " + rs.getString("address"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	// UPDATE Operation: Update a student's details
	public  void updateCustomers(String newfirstName, String newlastName, String newEmail, String newmobileNumber,
			String address) {
		String sql = "UPDATE registrationdb SET firstName = ?, lastname = ?, email = ?, mobileNumber = ?, address = ? WHERE address = ?";
		try { 
			conn = DBUtils.getConnection(); 
		
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, newfirstName);
			pstmt.setString(2, newlastName);
			pstmt.setString(3, newEmail);
			pstmt.setString(4, newmobileNumber);
			pstmt.setString(5, address);
			pstmt.setString(6, address);
			int rowsAffected = pstmt.executeUpdate();
			System.out.println(rowsAffected + " row(s) updated.");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	// DELETE Operation: Delete a student
	public  void deleteCustomers(String address) {
	/*	String sql = "DELETE FROM registrationdb WHERE address = ?";
		try { 
			conn = DBUtils.getConnection(); 
				PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, address);
			int rowsAffected = pstmt.executeUpdate();
			System.out.println(rowsAffected + " row(s) deleted.");
		} catch (SQLException e) {
			e.printStackTrace();
		}*/
	}

	
	//login successfully or not
	
	public User authenticateUser(User user){
		System.out.println();
		conn = DBUtils.getConnection();
        try{
        	PreparedStatement stmt= conn.prepareStatement(SQLConstants.SQL_USER_LOGIN);
        	stmt.setString(1, user.getUserName());
        	stmt.setString(2,user.getPassword());
        	stmt.setString(3, user.getRole());
        
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                return user;
            }
 
        } catch (SQLException sqlExcep){
            System.out.println(sqlExcep);
        } catch (Exception excep){
            excep.printStackTrace();
        }
        return null;
    }
	
	}




