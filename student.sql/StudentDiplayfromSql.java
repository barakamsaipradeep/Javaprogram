package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDiplayfromSql {
	public static void main(String[] args) {

		String sql = "SELECT * FROM students";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				System.out.println("ID:" + rs.getInt("id"));
				System.out.println("Name:" + rs.getString("name"));
				System.out.println("Email:" + rs.getString("email"));
				System.out.println("Age:" + rs.getInt("age"));
				System.out.println("Course:" + rs.getString("course"));

				System.out.println("----------------");
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}
	}
}
