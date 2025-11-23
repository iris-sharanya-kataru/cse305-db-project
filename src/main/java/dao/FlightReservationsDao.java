package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.FlightReservations;

public class FlightReservationsDao {

    public List<FlightReservations> getReservations(int FlightNum, String airlineID, String CustomerName) {

        /*
         * The students code to fetch data from the database will be written here
         * Query to get flight reservations based on FlightNum OR CustomerName passed
         * Only one of the two strings will be set, either (FlightNum = 0 and airlineID="") or CustomerName = "" depending on query
         */

        List<FlightReservations> reservations = new ArrayList<FlightReservations>();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Either search by flight (FlightNum + airlineID) OR by customer name
            if (CustomerName != null && !CustomerName.trim().isEmpty()) {
                // Search by customer name (first or last name contains the keyword)
                String sql =
                        "SELECT r.ResrNo, r.ResrDate, r.TotalFare, r.BookingFee, r.RepSSN, " +
                                "       p.FirstName, p.LastName " +
                                "FROM Reservation r " +
                                "JOIN Customer c ON r.AccountNo = c.AccountNo " +
                                "JOIN Person p   ON c.Id = p.Id " +
                                "WHERE p.FirstName LIKE ? OR p.LastName LIKE ? " +
                                "ORDER BY r.ResrDate DESC";

                stmt = conn.prepareStatement(sql);
                String like = "%" + CustomerName.trim() + "%";
                stmt.setString(1, like);
                stmt.setString(2, like);

            } else {
                // Search by flight number + airlineID
                String sql =
                        "SELECT DISTINCT r.ResrNo, r.ResrDate, r.TotalFare, r.BookingFee, r.RepSSN, " +
                                "       p.FirstName, p.LastName " +
                                "FROM Reservation r " +
                                "JOIN Includes i  ON r.ResrNo   = i.ResrNo " +
                                "JOIN Customer c  ON r.AccountNo = c.AccountNo " +
                                "JOIN Person p    ON c.Id        = p.Id " +
                                "WHERE i.FlightNo = ? AND i.AirlineID = ? " +
                                "ORDER BY r.ResrDate DESC";

                stmt = conn.prepareStatement(sql);
                stmt.setInt(1, FlightNum);
                stmt.setString(2, airlineID);
            }

            rs = stmt.executeQuery();

            while (rs.next()) {
                FlightReservations reservation = new FlightReservations();

                reservation.setResrNo(rs.getInt("ResrNo"));
                reservation.setResrDate(rs.getString("ResrDate")); // toString of datetime is fine for JSP
                reservation.setTotalFare(rs.getDouble("TotalFare"));
                reservation.setBookingFee(rs.getDouble("BookingFee"));

                // RepSSN can be NULL
                Object rep = rs.getObject("RepSSN");
                reservation.setRepSSN(rep != null ? String.valueOf(rs.getInt("RepSSN")) : null);

                reservation.setFirstName(rs.getString("FirstName"));
                reservation.setLastName(rs.getString("LastName"));

                reservations.add(reservation);
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignore) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException ignore) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignore) {}
        }

        return reservations;

    }

    public List<FlightReservations> getRevenueSummary(int FlightNum, String airlineID, String CustomerName, String destCity) {

        /*
         * The students code to fetch data from the database will be written here
         * Query to get flight reservations based on FlightNum OR CustomerName passed
         * Only one of the two strings will be set, either (FlightNum = 0 and airlineID = "") or CustomerName = ""
         * or destCity = "" depending on query
         */

        List<FlightReservations> reservations = new ArrayList<FlightReservations>();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Build query based on which parameter is set.
            // return ResrNo + total revenue (sum of TotalFare) for that reservation.
            String sql = null;

            if (CustomerName != null && !CustomerName.trim().isEmpty()) {
                // Revenue by customer name
                sql =
                        "SELECT r.ResrNo, SUM(r.TotalFare) AS Revenue " +
                                "FROM Reservation r " +
                                "JOIN Customer c ON r.AccountNo = c.AccountNo " +
                                "JOIN Person p   ON c.Id = p.Id " +
                                "WHERE p.FirstName LIKE ? OR p.LastName LIKE ? " +
                                "GROUP BY r.ResrNo";

                stmt = conn.prepareStatement(sql);
                String like = "%" + CustomerName.trim() + "%";
                stmt.setString(1, like);
                stmt.setString(2, like);

            } else if (destCity != null && !destCity.trim().isEmpty()) {
                // Revenue by destination city
                sql =
                        "SELECT r.ResrNo, SUM(r.TotalFare) AS Revenue " +
                                "FROM Reservation r " +
                                "JOIN Includes i ON r.ResrNo = i.ResrNo " +
                                "JOIN Leg l      ON i.AirlineID = l.AirlineID AND i.FlightNo = l.FlightNo AND i.LegNo = l.LegNo " +
                                "JOIN Airport a  ON l.ArrAirportID = a.AirportID " +
                                "WHERE a.City LIKE ? " +
                                "GROUP BY r.ResrNo";

                stmt = conn.prepareStatement(sql);
                stmt.setString(1, "%" + destCity.trim() + "%");

            } else {
                // Revenue by flight (FlightNum + airlineID)
                sql =
                        "SELECT r.ResrNo, SUM(r.TotalFare) AS Revenue " +
                                "FROM Reservation r " +
                                "JOIN Includes i ON r.ResrNo = i.ResrNo " +
                                "WHERE i.FlightNo = ? AND i.AirlineID = ? " +
                                "GROUP BY r.ResrNo";

                stmt = conn.prepareStatement(sql);
                stmt.setInt(1, FlightNum);
                stmt.setString(2, airlineID);
            }

            rs = stmt.executeQuery();

            while (rs.next()) {
                FlightReservations reservation = new FlightReservations();
                reservation.setResrNo(rs.getInt("ResrNo"));
                reservation.setRevenue(rs.getDouble("Revenue"));
                reservations.add(reservation);
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignore) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException ignore) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignore) {}
        }

        return reservations;

    }


    public List<FlightReservations> getPassengerList(int FlightNum, String AirlineID) {

        /*
         * The students code to fetch data from the database will be written here
         * Query to get passenger list given flight number and Airline ID
         */

        List<FlightReservations> reservations = new ArrayList<FlightReservations>();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Get distinct passengers for a given flight
            String sql =
                    "SELECT DISTINCT rp.Id AS PassengerID, p.FirstName, p.LastName " +
                            "FROM Includes i " +
                            "JOIN ReservationPassenger rp ON i.ResrNo = rp.ResrNo " +
                            "JOIN Person p ON rp.Id = p.Id " +
                            "WHERE i.FlightNo = ? AND i.AirlineID = ? " +
                            "ORDER BY p.LastName, p.FirstName";

            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, FlightNum);
            stmt.setString(2, AirlineID);

            rs = stmt.executeQuery();

            while (rs.next()) {
                FlightReservations reservation = new FlightReservations();
                reservation.setPassengerID(rs.getInt("PassengerID"));
                reservation.setFirstName(rs.getString("FirstName"));
                reservation.setLastName(rs.getString("LastName"));
                reservations.add(reservation);
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignore) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException ignore) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignore) {}
        }

        return reservations;

    }

    public List<FlightReservations> getCurrentReservations(int accountNo) {

        /*
         * The students code to fetch data from the database will be written here
         * Query to get current flight reservations based on accountno
         */

        List<FlightReservations> reservations = new ArrayList<FlightReservations>();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // "Current" = reservations with date today or in the future
            String sql =
                    "SELECT ResrNo, ResrDate, TotalFare, BookingFee, RepSSN " +
                            "FROM Reservation " +
                            "WHERE AccountNo = ? AND DATE(ResrDate) >= CURDATE() " +
                            "ORDER BY ResrDate";

            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, accountNo);

            rs = stmt.executeQuery();

            while (rs.next()) {
                FlightReservations reservation = new FlightReservations();

                reservation.setResrNo(rs.getInt("ResrNo"));
                reservation.setResrDate(rs.getString("ResrDate"));
                reservation.setTotalFare(rs.getDouble("TotalFare"));
                reservation.setBookingFee(rs.getDouble("BookingFee"));

                Object rep = rs.getObject("RepSSN");
                reservation.setRepSSN(rep != null ? String.valueOf(rs.getInt("RepSSN")) : null);

                reservation.setAccountNo(accountNo);

                reservations.add(reservation);
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignore) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException ignore) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignore) {}
        }

        return reservations;

    }

    public List<FlightReservations> getAllReservations(int accountNo) {

        /*
         * The students code to fetch data from the database will be written here
         * Query to get all flight reservations based on accountno
         */

        List<FlightReservations> reservations = new ArrayList<FlightReservations>();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            String sql =
                    "SELECT ResrNo, ResrDate, TotalFare, BookingFee, RepSSN " +
                            "FROM Reservation " +
                            "WHERE AccountNo = ? " +
                            "ORDER BY ResrDate DESC";

            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, accountNo);

            rs = stmt.executeQuery();

            while (rs.next()) {
                FlightReservations reservation = new FlightReservations();

                reservation.setResrNo(rs.getInt("ResrNo"));
                reservation.setResrDate(rs.getString("ResrDate"));
                reservation.setTotalFare(rs.getDouble("TotalFare"));
                reservation.setBookingFee(rs.getDouble("BookingFee"));

                Object rep = rs.getObject("RepSSN");
                reservation.setRepSSN(rep != null ? String.valueOf(rs.getInt("RepSSN")) : null);

                reservation.setAccountNo(accountNo);

                reservations.add(reservation);
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (SQLException ignore) {}
            try { if (stmt != null) stmt.close(); } catch (SQLException ignore) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignore) {}
        }

        return reservations;

    }

    public String cancelReservation(int resrNo) {

        /*
         * The students code to fetch data from the database will be written here
         * Query to get cancel reservations based on resrNo
         * The sample code returns "success" by default.
         * You need to handle the database deletion and return "success" or "failure" based on result of the database deletion.
         */

        Connection conn = null;
        PreparedStatement deleteReservationPassengerStmt = null;
        PreparedStatement deleteIncludesStmt = null;
        PreparedStatement deleteReservationStmt = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // Delete children first to satisfy FK constraints
            String deleteReservationPassengerSql =
                    "DELETE FROM ReservationPassenger WHERE ResrNo = ?";
            deleteReservationPassengerStmt = conn.prepareStatement(deleteReservationPassengerSql);
            deleteReservationPassengerStmt.setInt(1, resrNo);
            deleteReservationPassengerStmt.executeUpdate();

            String deleteIncludesSql =
                    "DELETE FROM Includes WHERE ResrNo = ?";
            deleteIncludesStmt = conn.prepareStatement(deleteIncludesSql);
            deleteIncludesStmt.setInt(1, resrNo);
            deleteIncludesStmt.executeUpdate();

            // Finally delete the reservation itself
            String deleteReservationSql =
                    "DELETE FROM Reservation WHERE ResrNo = ?";
            deleteReservationStmt = conn.prepareStatement(deleteReservationSql);
            deleteReservationStmt.setInt(1, resrNo);

            int affected = deleteReservationStmt.executeUpdate();

            if (affected > 0) {
                conn.commit();
                return "success";
            } else {
                conn.rollback();
                return "failure";
            }

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ignore) {}
            return "failure";

        } finally {
            try { if (deleteReservationPassengerStmt != null) deleteReservationPassengerStmt.close(); } catch (SQLException ignore) {}
            try { if (deleteIncludesStmt != null) deleteIncludesStmt.close(); } catch (SQLException ignore) {}
            try { if (deleteReservationStmt != null) deleteReservationStmt.close(); } catch (SQLException ignore) {}
            try { if (conn != null) conn.setAutoCommit(true); } catch (SQLException ignore) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignore) {}
        }
    }
}