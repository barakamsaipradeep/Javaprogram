package com.student;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;

public class DeleteStudent {
public static void main(String[] args) {
	String sql = "DELETE FROM students WHERE id = ?";
	try(Connection con=DBConnection.getConnection();
			PreparedStatement ps =con.prepareStatement(sql)){
		
		ps.setInt(1, 1);
		int result = ps.executeUpdate();
		if(result>0) {
			System.out.println("Student deleted sucessfully!");
		}else {
			System.out.println("Student was not found!");
		}
	}catch(SQLException e) {
		e.printStackTrace();
	}
}
}
