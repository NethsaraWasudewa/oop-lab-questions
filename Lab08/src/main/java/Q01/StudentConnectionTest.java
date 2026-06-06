package lab08;

import java.sql.Connection;
import java.sql.SQLException;

public class StudentConnectionTest {
    public static void main(String[] args) {
        try (Connection connection = StudentDatabaseConnection.getConnection()) {
            System.out.println("Database connected successfully."); // [cite: 622]
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage()); // [cite: 623]
        }
    }
}