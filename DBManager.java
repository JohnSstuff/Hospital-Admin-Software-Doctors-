//Author: Princess Chriscent Eshun pe79
package demo;

import java.sql.*;

public class DBManager {
    private static final String DB_URL = "jdbc:mysql://dragon.kent.ac.uk/(login creditials)";
    private static final String DB_USER = "";
    private static final String DB_PASSWORD = "";
    private Connection connection;

    // Constructor to establish a database connection
    public DBManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL driver
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    // Method to get the stored password for a given username
    public String getPassword(String username) {
        String password = null;
        String query = "SELECT password FROM users WHERE username = ?";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                password = rs.getString("password"); // Retrieve stored password
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return password; // Returns password if user exists, otherwise null
    }

    // Method to get the welcome message for a given user
    public String getUserMessage(String username) {
        String message = null;
        String query = "SELECT message FROM users WHERE username = ?";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                message = rs.getString("message"); // Retrieve user-specific message
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return message; // Returns message if user exists, otherwise null
    }
    // Method to retrieve the role of a user
    public String getUserRole(String username, String password) {
        String role = null;
        String query = "SELECT role FROM users WHERE username = ? AND password = ?";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                role = rs.getString("role");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return role;
    }

    // Method to log access into the access_logs table
    public void logAccess(String username, String role) {
        String query = "INSERT INTO access_logs (username, role, access_time) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, username);
            stmt.setString(2, role);
            stmt.setTimestamp(3, Timestamp.valueOf(java.time.LocalDateTime.now()));
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Method to close the database connection
    public void closeConnection() {
        try {
            if (connection != null) connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
