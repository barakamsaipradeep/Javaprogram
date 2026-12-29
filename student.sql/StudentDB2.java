package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentDB2 {
	public static void main(String[] args) {
		java.util.Scanner s = new Scanner(System.in);
		System.out.println("Enter Student Name: ");
		String name = s.nextLine();

		System.out.println("Enter your rollno :");
		String rollno = s.nextLine();

		System.out.println("Enter you marks:");
		int marks = s.nextInt();
//		s.nextLine();

		String sql = "INSERT INTO STUDENT" + "(name, rollno, marks)" + "VALUES(?, ?, ?)";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, name);
			ps.setString(2, rollno);
			ps.setInt(3, marks);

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
