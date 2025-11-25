package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Customer;


public class CustomerDao {
    /*
     * This class handles all the database operations related to the customer table
     */

    /**
     * @return List of Customer objects
     */
    public List<Customer> getCustomers() {
        /*
         * This method fetches one or more customers and returns it as an ArrayList
         */

        List<Customer> customers = new ArrayList<Customer>();

        /*
         * The students code to fetch data from the database will be written here
         * Each record is required to be encapsulated as a "Customer" class object and added to the "customers" List
         */

        String sql = "SELECT c.AccountNo, c.Email, c.CreditCardNo, c.Rating, " +
                "p.FirstName, p.LastName, p.Address, p.City, p.State, p.ZipCode " +
                "FROM Customer c " +
                "JOIN Person p ON c.Id = p.Id " +
                "ORDER BY c.AccountNo";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Customer customer = new Customer();
                customer.setAccountNo(rs.getInt("AccountNo"));
                customer.setEmail(rs.getString("Email"));
                customer.setCreditCard(rs.getString("CreditCardNo"));
                customer.setRating(rs.getInt("Rating"));
                customer.setFirstName(rs.getString("FirstName"));
                customer.setLastName(rs.getString("LastName"));
                customer.setAddress(rs.getString("Address"));
                customer.setCity(rs.getString("City"));
                customer.setState(rs.getString("State"));
                customer.setZipCode(rs.getInt("ZipCode"));
                customers.add(customer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return customers;
    }


    public Customer getHighestRevenueCustomer() {
        /*
         * This method fetches the customer who generated the highest total revenue and returns it
         * The students code to fetch data from the database will be written here
         * The customer record is required to be encapsulated as a "Customer" class object
         */

        String sql = "SELECT c.AccountNo, p.FirstName, p.LastName, SUM(r.TotalFare) as TotalRevenue " +
                "FROM Customer c " +
                "JOIN Person p ON c.Id = p.Id " +
                "JOIN Reservation r ON c.AccountNo = r.AccountNo " +
                "GROUP BY c.AccountNo, p.FirstName, p.LastName " +
                "ORDER BY TotalRevenue DESC " +
                "LIMIT 1";

        Customer customer = new Customer();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                customer.setAccountNo(rs.getInt("AccountNo"));
                customer.setFirstName(rs.getString("FirstName"));
                customer.setLastName(rs.getString("LastName"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return customer;

    }

    public List<Customer> getCustomerMailingList() {

        /*
         * This method fetches the all customer mailing details and returns it
         * The students code to fetch data from the database will be written here
         * Each customer record is required to be encapsulated as a "Customer" class object and added to the "customers" List
         */


        List<Customer> customers = new ArrayList<Customer>();

        String sql = "SELECT c.Email, p.FirstName, p.LastName, p.Address, p.City, p.State, p.ZipCode " +
                "FROM Customer c " +
                "JOIN Person p ON c.Id = p.Id " +
                "ORDER BY p.LastName, p.FirstName";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Customer customer = new Customer();
                customer.setEmail(rs.getString("Email"));
                customer.setFirstName(rs.getString("FirstName"));
                customer.setLastName(rs.getString("LastName"));
                customer.setAddress(rs.getString("Address"));
                customer.setCity(rs.getString("City"));
                customer.setState(rs.getString("State"));
                customer.setZipCode(rs.getInt("ZipCode"));
                customers.add(customer);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return customers;
    }

    public Customer getCustomer(int accountNo) {

        /*
         * This method fetches the customer details and returns it
         * accountNo, which is the Customer's accountNo who's details have to be fetched, is given as method parameter
         * The students code to fetch data from the database will be written here
         * The customer record is required to be encapsulated as a "Customer" class object
         */

        Customer customer = new Customer();

        String sql = "SELECT c.AccountNo, c.Email, c.CreditCardNo, c.Rating, " +
                "p.FirstName, p.LastName, p.Address, p.City, p.State, p.ZipCode " +
                "FROM Customer c " +
                "JOIN Person p ON c.Id = p.Id " +
                "WHERE c.AccountNo = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accountNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    customer.setAccountNo(rs.getInt("AccountNo"));
                    customer.setEmail(rs.getString("Email"));
                    customer.setCreditCard(rs.getString("CreditCardNo"));
                    customer.setRating(rs.getInt("Rating"));
                    customer.setFirstName(rs.getString("FirstName"));
                    customer.setLastName(rs.getString("LastName"));
                    customer.setAddress(rs.getString("Address"));
                    customer.setCity(rs.getString("City"));
                    customer.setState(rs.getString("State"));
                    customer.setZipCode(rs.getInt("ZipCode"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return customer;
    }

    public String deleteCustomer(int accountNo) {

        /*
         * This method deletes a customer returns "success" string on success, else returns "failure"
         * The students code to delete the data from the database will be written here
         * accountNo, which is the Customer's accountNo who's details have to be deleted, is given as method parameter
         */

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            String getIdSql = "SELECT Id, Email FROM Customer WHERE AccountNo = ?";
            int personId = -1;
            String email = null;

            try (PreparedStatement ps = conn.prepareStatement(getIdSql)) {
                ps.setInt(1, accountNo);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        personId = rs.getInt("Id");
                        email = rs.getString("Email");
                    } else {
                        conn.rollback();
                        return "failure";
                    }
                }
            }

            // Delete from CustomerPreferences
            String deletePrefSql = "DELETE FROM CustomerPreferences WHERE AccountNo = ?";
            try (PreparedStatement ps = conn.prepareStatement(deletePrefSql)) {
                ps.setInt(1, accountNo);
                ps.executeUpdate();
            }

            // Delete from Auctions
            String deleteAuctionsSql = "DELETE FROM Auctions WHERE AccountNo = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteAuctionsSql)) {
                ps.setInt(1, accountNo);
                ps.executeUpdate();
            }

            // Delete from ReservationPassenger
            String deleteResPaxSql = "DELETE FROM ReservationPassenger WHERE AccountNo = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteResPaxSql)) {
                ps.setInt(1, accountNo);
                ps.executeUpdate();
            }

            // Delete from Passenger
            String deletePassengerSql = "DELETE FROM Passenger WHERE AccountNo = ?";
            try (PreparedStatement ps = conn.prepareStatement(deletePassengerSql)) {
                ps.setInt(1, accountNo);
                ps.executeUpdate();
            }

            // Delete reservations
            String deleteIncludesSql = "DELETE FROM Includes WHERE ResrNo IN (SELECT ResrNo FROM Reservation WHERE AccountNo = ?)";
            try (PreparedStatement ps = conn.prepareStatement(deleteIncludesSql)) {
                ps.setInt(1, accountNo);
                ps.executeUpdate();
            }

            String deleteReservationSql = "DELETE FROM Reservation WHERE AccountNo = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteReservationSql)) {
                ps.setInt(1, accountNo);
                ps.executeUpdate();
            }

            // Delete from Customer
            String deleteCustomerSql = "DELETE FROM Customer WHERE AccountNo = ?";
            try (PreparedStatement ps = conn.prepareStatement(deleteCustomerSql)) {
                ps.setInt(1, accountNo);
                int rowsAffected = ps.executeUpdate();
                if (rowsAffected == 0) {
                    conn.rollback();
                    return "failure";
                }
            }

            // Delete from Person
            String deletePersonSql = "DELETE FROM Person WHERE Id = ?";
            try (PreparedStatement ps = conn.prepareStatement(deletePersonSql)) {
                ps.setInt(1, personId);
                ps.executeUpdate();
            }

            // Delete from Login (using email as username)
            if (email != null) {
                String deleteLoginSql = "DELETE FROM Login WHERE Username = ?";
                try (PreparedStatement ps = conn.prepareStatement(deleteLoginSql)) {
                    ps.setString(1, email);
                    ps.executeUpdate();
                }
            }

            conn.commit();
            return "success";

        } catch (Exception e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return "failure";
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }


    public int getCustomerID(String emailAddress) {
        /*
         * This method returns the Customer's ID based on the provided email address
         * The students code to fetch data from the database will be written here
         * username, which is the email address of the customer, who's ID has to be returned, is given as method parameter
         * The Customer's ID(accountNo) is required to be returned as a String
         */

        String sql = "SELECT AccountNo FROM Customer WHERE Email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emailAddress);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("AccountNo");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }


    public String addCustomer(Customer customer) {

        /*
         * All the values of the add customer form are encapsulated in the customer object.
         * These can be accessed by getter methods (see Customer class in model package).
         * e.g. firstName can be accessed by customer.getFirstName() method.
         * The sample code returns "success" by default.
         * You need to handle the database insertion of the customer details and return "success" or "failure" based on result of the database insertion.
         */

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // get the next Person Id
            String getMaxIdSql = "SELECT COALESCE(MAX(Id), 0) + 1 AS NextId FROM Person";
            int personId = 1;
            try (PreparedStatement ps = conn.prepareStatement(getMaxIdSql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    personId = rs.getInt("NextId");
                }
            }

            // Insert into Person table
            String insertPersonSql = "INSERT INTO Person (Id, FirstName, LastName, Address, City, State, ZipCode) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertPersonSql)) {
                ps.setInt(1, personId);
                ps.setString(2, customer.getFirstName());
                ps.setString(3, customer.getLastName());
                ps.setString(4, customer.getAddress());
                ps.setString(5, customer.getCity());
                ps.setString(6, customer.getState());
                ps.setInt(7, customer.getZipCode());
                ps.executeUpdate();
            }

            // Get the next Account Number
            String getMaxAccountSql = "SELECT COALESCE(MAX(AccountNo), 0) + 1 AS NextAccountNo FROM Customer";
            int accountNo = 1;
            try (PreparedStatement ps = conn.prepareStatement(getMaxAccountSql);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    accountNo = rs.getInt("NextAccountNo");
                }
            }

            // Insert into Customer table
            String insertCustomerSql = "INSERT INTO Customer (Id, AccountNo, CreditCardNo, Email, CreationDate, Rating) " +
                    "VALUES (?, ?, ?, ?, NOW(), ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertCustomerSql)) {
                ps.setInt(1, personId);
                ps.setInt(2, accountNo);
                ps.setString(3, customer.getCreditCard());
                ps.setString(4, customer.getEmail());
                ps.setInt(5, customer.getRating());
                ps.executeUpdate();
            }


            conn.commit();
            return "success";

        } catch (Exception e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return "failure";
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }

    public String editCustomer(Customer customer) {
        /*
         * All the values of the edit customer form are encapsulated in the customer object.
         * These can be accessed by getter methods (see Customer class in model package).
         * e.g. firstName can be accessed by customer.getFirstName() method.
         * The sample code returns "success" by default.
         * You need to handle the database update and return "success" or "failure" based on result of the database update.
         */

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // get the Person Id and old Email for this customer
            String getIdSql = "SELECT Id, Email FROM Customer WHERE AccountNo = ?";
            int personId = -1;
            String oldEmail = null;
            try (PreparedStatement ps = conn.prepareStatement(getIdSql)) {
                ps.setInt(1, customer.getAccountNo());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        personId = rs.getInt("Id");
                        oldEmail = rs.getString("Email");
                    } else {
                        conn.rollback();
                        return "failure";
                    }
                }
            }

            // Update Person table
            String updatePersonSql = "UPDATE Person SET FirstName = ?, LastName = ?, Address = ?, " +
                    "City = ?, State = ?, ZipCode = ? WHERE Id = ?";
            try (PreparedStatement ps = conn.prepareStatement(updatePersonSql)) {
                ps.setString(1, customer.getFirstName());
                ps.setString(2, customer.getLastName());
                ps.setString(3, customer.getAddress());
                ps.setString(4, customer.getCity());
                ps.setString(5, customer.getState());
                ps.setInt(6, customer.getZipCode());
                ps.setInt(7, personId);
                ps.executeUpdate();
            }

            // Update Customer table
            String updateCustomerSql = "UPDATE Customer SET CreditCardNo = ?, Email = ?, Rating = ? " +
                    "WHERE AccountNo = ?";
            try (PreparedStatement ps = conn.prepareStatement(updateCustomerSql)) {
                ps.setString(1, customer.getCreditCard());
                ps.setString(2, customer.getEmail());
                ps.setInt(3, customer.getRating());
                ps.setInt(4, customer.getAccountNo());
                int rowsAffected = ps.executeUpdate();
                if (rowsAffected == 0) {
                    conn.rollback();
                    return "failure";
                }
            }

            // Update Login table if email has changed
            if (oldEmail != null && !oldEmail.equals(customer.getEmail())) {
                String updateLoginSql = "UPDATE Login SET Username = ? WHERE Username = ?";
                try (PreparedStatement ps = conn.prepareStatement(updateLoginSql)) {
                    ps.setString(1, customer.getEmail());
                    ps.setString(2, oldEmail);
                    ps.executeUpdate();
                }
            }

            conn.commit();
            return "success";

        } catch (Exception e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return "failure";
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

    }

}
