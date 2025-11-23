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
            
            // check if tables exist, if not initialize
            conn.close();
            conn = getConnection();
            if (!tablesExist(conn)) {
                System.out.println("Database empty, initializing schema and data...");
                runSqlScript(conn, "schema.sql");
                runSqlScript(conn, "data.sql");
                System.out.println("Database initialized successfully.");
            }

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

    private static boolean tablesExist(Connection conn) throws SQLException {
        java.sql.DatabaseMetaData meta = conn.getMetaData();
        java.sql.ResultSet res = meta.getTables(null, null, "Airline", new String[] {"TABLE"});
        return res.next();
    }

    private static void runSqlScript(Connection conn, String resourceName) {
        try (java.io.InputStream is = DBConnection.class.getClassLoader().getResourceAsStream(resourceName);
             java.util.Scanner scanner = new java.util.Scanner(is, "UTF-8")) {
            
            if (is == null) {
                System.err.println("Could not find resource: " + resourceName);
                return;
            }

            scanner.useDelimiter(";");
            Statement stmt = conn.createStatement();
            while (scanner.hasNext()) {
                String sql = scanner.next().trim();
                if (!sql.isEmpty()) {
                    try {
                        stmt.execute(sql);
                    } catch (SQLException e) {
                        System.err.println("Error executing statement: " + sql);
                        e.printStackTrace();
                    }
                }
            }
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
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
