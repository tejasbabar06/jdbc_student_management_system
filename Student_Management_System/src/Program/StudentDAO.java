package Program;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {
	public void insertStudent(Student s) {
		try {
			Connection con = DBConnection.getConnection();
			String query = "INSERT INTO student VALUES(?, ?, ?)";
			PreparedStatement ps = con.prepareStatement(query);
			
			ps.setInt(1, s.id);
			ps.setString(2, s.name);
			ps.setInt(3,  s.marks);
			
			ps.executeUpdate();
			System.out.println("Student inserted!!!");
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void viewStudents() {
		try {
			Connection con = DBConnection.getConnection();
			ResultSet rs = con.createStatement().executeQuery("SELECT * FROM student");
			
			while(rs.next()) {
				System.out.println(
				rs.getInt("id") + "" + 
				rs.getString("name") + " " +
				rs.getInt("marks")
				);
			}
			
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
