package exceptionhandiling;
import java.io.*;
public class CheckException {
public static void main(String[] args) {
	try {
		FileReader file=new FileReader("student.txt");
		System.out.println("File opened");
	}
	catch(IOException e) {
		System.out.println(e.getMessage());
		
	}
}
}
