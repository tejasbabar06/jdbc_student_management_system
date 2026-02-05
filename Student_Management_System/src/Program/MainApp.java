package Program;
import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StudentDAO dao = new StudentDAO();
		
		System.out.println("1. Insert Student");
		System.out.println("2. View Students");
		int choice = sc.nextInt();
		
		if (choice == 1) {
			 System.out.print("Enter ID: ");
			 int id = sc.nextInt();
			 System.out.print("Enter Name: ");
			 String name = sc.next();
			 System.out.print("Enter Marks: ");
			 int marks = sc.nextInt();
			 Student s = new Student(id, name, marks);
			 dao.insertStudent(s);
			 } else if (choice == 2) {
			 dao.viewStudents();
			 }
	}
}
