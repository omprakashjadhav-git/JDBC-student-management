import java.sql.*;
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root"; // use your MySQL username
        String password = "your_mysql_password"; // use your MySQL password

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             Scanner sc = new Scanner(System.in)) {

            System.out.println("1. Insert\n2. View");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                String sql = "INSERT INTO students VALUES(" + id + ", '" + name + "')";
                stmt.executeUpdate(sql);
                System.out.println("Student inserted.");
            } else if (choice == 2) {
                ResultSet rs = stmt.executeQuery("SELECT * FROM students");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " - " + rs.getString("name"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
