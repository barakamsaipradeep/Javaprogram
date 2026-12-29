package com.student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class Update {
	public static void main(String[] args) {
		String sql="UPDATE students SET course =? WHERE id =?";
		
		try(Connection con =DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)){
			ps.setString(1,  "Spring Boot");
			ps.setInt(2,  2);
			int result = ps.executeUpdate();
			if(result>0) {
				System.out.println("Student Updated Sucessfully!");
			}
			else{
				System.out.println("Student Not Found!");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	

}
