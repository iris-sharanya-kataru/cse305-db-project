package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "cse305";

    private static final String USER = "root";
    private static final String PASSWORD = "Password!"; 

    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL + DB_NAME + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC", USER, PASSWORD);
    }

    public static void createDatabaseIfNotExists() {
        Connection conn = null;
        Statement stmt = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC", USER, PASSWORD);
            stmt = conn.createStatement();
            
            String sql = "CREATE DATABASE IF NOT EXISTS " + DB_NAME;
            stmt.executeUpdate(sql);
            System.out.println("Database '" + DB_NAME + "' checked/created successfully.");
            
        } catch (SQLException ex) {
            System.err.println("Error during setup: " + ex.getMessage());
            System.err.println("Make sure your local MySQL root password is 'root'.");
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        createDatabaseIfNotExists();
        try {
            Connection conn = getConnection();
            if (conn != null) {
                System.out.println("Connection to database '" + DB_NAME + "' successful!");
                conn.close();
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Failed to connect to database.");
            e.printStackTrace();
        }
    }
}
