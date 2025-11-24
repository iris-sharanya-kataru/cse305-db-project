package dao;

import model.Login;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDao {
    /*
     * This class handles all the database operations related to login functionality
     */

    public Login login(String username, String password) {
        /*
         * Return a Login object with role as "manager", "customerRepresentative" or "customer" if successful login
         * Else, return null
         * The role depends on the type of the user, which has to be handled in the database
         * username, which is the email address of the user, is given as method parameter
         * password, which is the password of the user, is given as method parameter
         * Query to verify the username and password and fetch the role of the user, must be implemented
         */

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Login login = null;

        try {
            conn = DBConnection.getConnection();

            // verify username and password
            String sql = "SELECT Username, Password, Role FROM Login WHERE Username = ? AND Password = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            rs = ps.executeQuery();

            if (rs.next()) {
                login = new Login();
                login.setUsername(rs.getString("Username"));
                login.setPassword(rs.getString("Password"));
                login.setRole(rs.getString("Role"));
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return login;
    }

    public String addUser(Login login) {
        /*
         * Query to insert a new record for user login must be implemented
         * login, which is the "Login" Class object containing username and password for the new user, is given as method parameter
         * The username and password from login can get accessed using getter methods in the "Login" model
         * e.g. getUsername() method will return the username encapsulated in login object
         * Return "success" on successful insertion of a new user
         * Return "failure" for an unsuccessful database operation
         */

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBConnection.getConnection();

            String sql = "INSERT INTO Login (Username, Password, Role) VALUES (?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, login.getUsername());
            ps.setString(2, login.getPassword());
            ps.setString(3, login.getRole());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                return "success";
            } else {
                return "failure";
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            return "failure";
        } finally {
            try {
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

}
