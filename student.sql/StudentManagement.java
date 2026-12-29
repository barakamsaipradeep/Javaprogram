package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentManagement {
	public static void main(String[] args) {
		java.util.Scanner s = new Scanner(System.in);
		System.out.println("Enter Student Name: ");
		String name = s.nextLine();

		System.out.println("Enter your mail ID :");
		String email = s.nextLine();

		System.out.println("Enter you age:");
		int age = s.nextInt();
		s.nextLine();
		System.out.println("Enter course");
		String course = s.nextLine();

		String sql = "INSERT INTO STUDENTS" + "(name, email, age, course)" + "VALUES(?, ?, ?,?)";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setInt(3, age);
			ps.setString(4, course);
			int result = ps.executeUpdate();
			if (result > 0) {
				System.out.println("Student Inserted Sucessfully!");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		s.close();
	}
}
