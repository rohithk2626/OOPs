// Experiment 13: JDBC CRUD operations on student records
// Requires MySQL Connector/J. See README.md for database setup.
import java.sql.*;
import java.util.Scanner;

class JDBCCrud {
    private static final String URL = "jdbc:mysql://localhost:3306/oopsdb";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            // Create table
            try (Statement st = con.createStatement()) {
                st.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                    "id INT PRIMARY KEY, name VARCHAR(50), marks DOUBLE)");
            }

            int choice;
            do {
                System.out.println("\n1.Insert  2.Display  3.Update  4.Delete  5.Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1: {
                        System.out.print("Enter ID, name and marks: ");
                        int id = sc.nextInt();
                        String name = sc.next();
                        double marks = sc.nextDouble();
                        String sql = "INSERT INTO students VALUES (?, ?, ?)";
                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setInt(1, id);
                            ps.setString(2, name);
                            ps.setDouble(3, marks);
                            ps.executeUpdate();
                            System.out.println("Record inserted");
                        }
                        break;
                    }
                    case 2: {
                        String sql = "SELECT * FROM students";
                        try (Statement st = con.createStatement();
                             ResultSet rs = st.executeQuery(sql)) {
                            System.out.println("ID\tName\tMarks");
                            while (rs.next())
                                System.out.println(rs.getInt("id") + "\t" +
                                    rs.getString("name") + "\t" +
                                    rs.getDouble("marks"));
                        }
                        break;
                    }
                    case 3: {
                        System.out.print("Enter ID and new marks: ");
                        int id = sc.nextInt();
                        double marks = sc.nextDouble();
                        try (PreparedStatement ps = con.prepareStatement(
                                "UPDATE students SET marks=? WHERE id=?")) {
                            ps.setDouble(1, marks);
                            ps.setInt(2, id);
                            System.out.println(ps.executeUpdate() + " record(s) updated");
                        }
                        break;
                    }
                    case 4: {
                        System.out.print("Enter ID to delete: ");
                        int id = sc.nextInt();
                        try (PreparedStatement ps = con.prepareStatement(
                                "DELETE FROM students WHERE id=?")) {
                            ps.setInt(1, id);
                            System.out.println(ps.executeUpdate() + " record(s) deleted");
                        }
                        break;
                    }
                    case 5:
                        System.out.println("Exiting");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } while (choice != 5);

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
