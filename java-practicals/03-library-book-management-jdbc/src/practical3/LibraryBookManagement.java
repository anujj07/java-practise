package practical3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class LibraryBookManagement {

    private static final String URL = "jdbc:postgresql://localhost:5432/librarydb";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "123";

    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException exception) {
            System.out.println("PostgreSQL JDBC Driver not found.");
            return;
        }

        try (Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

            boolean running = true;
            while (running) {
                System.out.println("\nLibrary Book Management System");
                System.out.println("1. Add Book");
                System.out.println("2. View Books");
                System.out.println("3. Search Book");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        addBook(connection, scanner);
                        break;
                    case 2:
                        viewBooks(connection);
                        break;
                    case 3:
                        searchBook(connection, scanner);
                        break;
                    case 4:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
        } catch (SQLException exception) {
            System.out.println("Database error: " + exception.getMessage());
        }
    }

    private static void addBook(Connection connection, Scanner scanner) throws SQLException {
        System.out.print("Enter title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        String sql = "INSERT INTO books(title, author, issued) VALUES (?, ?, FALSE)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, title);
            statement.setString(2, author);
            statement.executeUpdate();
            System.out.println("Book added successfully.");
        }
    }

    private static void viewBooks(Connection connection) throws SQLException {
        String sql = "SELECT id, title, author, issued FROM books";
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                System.out.printf("%d | %s | %s | Issued: %s%n",
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("author"),
                        resultSet.getBoolean("issued"));
            }
        }
    }

    private static void searchBook(Connection connection, Scanner scanner) throws SQLException {
        System.out.print("Enter book title to search: ");
        String keyword = scanner.nextLine();

        String sql = "SELECT id, title, author, issued FROM books WHERE title LIKE ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + keyword + "%");

            try (ResultSet resultSet = statement.executeQuery()) {
                boolean found = false;
                while (resultSet.next()) {
                    found = true;
                    System.out.printf("%d | %s | %s | Issued: %s%n",
                            resultSet.getInt("id"),
                            resultSet.getString("title"),
                            resultSet.getString("author"),
                            resultSet.getBoolean("issued"));
                }

                if (!found) {
                    System.out.println("No matching books found.");
                }
            }
        }
    }
}
