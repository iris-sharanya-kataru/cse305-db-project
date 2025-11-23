package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import java.text.ParseException;

import model.BookReservation;

public class BookReservationDao {

    // convert MM/DD/YYYY to YYYY-MM-DD
    private String convertDateFormat(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            SimpleDateFormat inputFormat = new SimpleDateFormat("MM/dd/yyyy");
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");
            return outputFormat.format(inputFormat.parse(dateStr));
        } catch (ParseException e) {
            e.printStackTrace();
            return dateStr; // Return as-is if parsing fails
        }
    }

    // Get next available reservation number (ResrNo)
    private int getNextReservationNumber(Connection conn) throws SQLException {
        String sql = "SELECT COALESCE(MAX(ResrNo), 0) + 1 AS nextNo FROM Reservation";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt("nextNo");
            } else {
                return 1; // table empty
            }
        }
    }

    // check if an employee with this SSN exists
    private boolean employeeExists(Connection conn, int repSSN) throws SQLException {
        String sql = "SELECT SSN FROM Employee WHERE SSN = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, repSSN);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next(); // true if a row exists
            }
        }
    }

    // get AccountNo directly from Customer table using Email
    private int getAccountNoFromEmail(Connection conn, String email) throws SQLException {
        String query = "SELECT AccountNo FROM Customer WHERE Email = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    // Return the AccountNo if match found
                    return rs.getInt("AccountNo");
                }
            }
        }

        // -1 means "no customer row with that email"
        return -1;
    }

    // get Person ID from AccountNo
    private int getPersonIdFromAccountNo(Connection conn, int accountNo) throws SQLException {
        String query = "SELECT Id FROM Customer WHERE AccountNo = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, accountNo);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("Id");
                }
            }
        }
        return -1;
    }

    public String bookOneWayRoundTripReservation(BookReservation bookRes) {

        /*
         * The students code to fetch data from the database will be written here
         * Query to book reservations based on bookRes object passed
         * repSSN will be set depending on who booked the reservation
         * Use getters to fetch the data from the object
         * The sample code returns "success" by default.
         * You need to handle the database deletion and return "success" or "failure" based on result of the database deletion.
         */

        Connection conn = null;
        PreparedStatement insertReservationStmt = null;
        PreparedStatement insertIncludesStmt = null;
        PreparedStatement insertReservationPassengerStmt = null;
        PreparedStatement checkPassengerStmt = null;
        PreparedStatement insertPassengerStmt = null;
        PreparedStatement getLegsStmt = null;
        ResultSet generatedKeys = null;
        ResultSet passengerCheckRs = null;
        ResultSet legsRs = null;

        try {
            // connection to the database
            conn = DBConnection.getConnection();

            // Use a transaction so that either ALL inserts succeed or NONE do
            conn.setAutoCommit(false);

            // compute a new ResrNo since the column is NOT AUTO_INCREMENT
            int resrNo = getNextReservationNumber(conn);

            // Get AccountNo from PassEmail
            int accountNo = getAccountNoFromEmail(conn, bookRes.getPassEmail());
            if (accountNo == -1) {
                System.err.println("Customer not found with email: " + bookRes.getPassEmail());
                conn.rollback();
                return "failure";
            }

            // Get Person ID from AccountNo (needed for Passenger table)
            int personId = getPersonIdFromAccountNo(conn, accountNo);
            if (personId == -1) {
                System.err.println("Person not found for AccountNo: " + accountNo);
                conn.rollback();
                return "failure";
            }

            //Determine if round-trip based on the value coming from JSP
            //    JSP sends: "oneway" or "roundtrip"
            String tripType = bookRes.getTypeOfTrip();
            boolean isRoundTrip = tripType != null &&
                    (tripType.equalsIgnoreCase("roundtrip") || tripType.equalsIgnoreCase("round-trip"));

            // Total fare
            double baseFarePerLeg = 150.00;
            int totalLegs = isRoundTrip ? 2 : 1;

            // Total before booking fee
            double totalBaseFare = baseFarePerLeg * totalLegs;

            // Booking fee = 10% of base fare
            double bookingFee = totalBaseFare * 0.10;

            // Final fare to charge
            double totalFare = totalBaseFare + bookingFee;

            // Get current timestamp for ResrDate
            String resrDate = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            );

            // Convert dates from MM/DD/YYYY format (from JSP) to YYYY-MM-DD (for database)
            String departureDate = convertDateFormat(bookRes.getDepartureDate());
            String returnDate = convertDateFormat(bookRes.getReturnDate());

            // Insert into Reservations table
            String insertReservationSql =
                    "INSERT INTO Reservation (ResrNo, ResrDate, BookingFee, TotalFare, RepSSN, AccountNo) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";

            insertReservationStmt = conn.prepareStatement(insertReservationSql);

            // param 1: ResrNo
            insertReservationStmt.setInt(1, resrNo);
            // param 2: ResrDate
            insertReservationStmt.setString(2, resrDate);
            // param 3: BookingFee
            insertReservationStmt.setDouble(3, bookingFee);
            // param 4: TotalFare
            insertReservationStmt.setDouble(4, totalFare);
            // param 5: RepSSN
            // RepSSN may be null for customer bookings, set only if it matches an Employee
            Integer repValue = null;
            if (bookRes.getRepSSN() != null && !bookRes.getRepSSN().isEmpty()) {
                try {
                    int repSSN = Integer.parseInt(bookRes.getRepSSN());
                    if (employeeExists(conn, repSSN)) {
                        repValue = repSSN;
                    } else {
                        System.err.println("Warning: RepSSN " + repSSN +
                                " not found in Employee table. Inserting NULL.");
                    }
                } catch (NumberFormatException nfe) {
                    System.err.println("Warning: RepSSN is not a valid integer: " + bookRes.getRepSSN());
                }
            }

            if (repValue != null) {
                insertReservationStmt.setInt(5, repValue);
            } else {
                insertReservationStmt.setNull(5, java.sql.Types.INTEGER);
            }
            // param 6: AccountNo
            insertReservationStmt.setInt(6, accountNo);

            int reservationRows = insertReservationStmt.executeUpdate();
            if (reservationRows == 0) {
                conn.rollback();
                return "failure";
            }

            // Check if Passenger exists, if not create one
            //     Passenger table: (Id, AccountNo) where Id is the Person.Id
            String checkPassengerSql =
                    "SELECT Id FROM Passenger WHERE Id = ? AND AccountNo = ?";
            checkPassengerStmt = conn.prepareStatement(checkPassengerSql);
            checkPassengerStmt.setInt(1, personId);
            checkPassengerStmt.setInt(2, accountNo);
            passengerCheckRs = checkPassengerStmt.executeQuery();

            if (!passengerCheckRs.next()) {
                // Passenger doesn't exist, create one
                String insertPassengerSql =
                        "INSERT INTO Passenger (Id, AccountNo) VALUES (?, ?)";
                insertPassengerStmt = conn.prepareStatement(insertPassengerSql);
                insertPassengerStmt.setInt(1, personId);
                insertPassengerStmt.setInt(2, accountNo);
                insertPassengerStmt.executeUpdate();
            }

            // Insert the flight leg(s) into Includes table
            String getLegsSql = "SELECT LegNo FROM Leg WHERE AirlineID = ? AND FlightNo = ? ORDER BY LegNo";
            String insertIncludesSql =
                    "INSERT INTO Includes (ResrNo, AirlineID, FlightNo, LegNo, Date) " +
                            "VALUES (?, ?, ?, ?, ?)";

            insertIncludesStmt = conn.prepareStatement(insertIncludesSql);
            getLegsStmt = conn.prepareStatement(getLegsSql);

            //Leg(s) for outbound flight
            getLegsStmt.setString(1, bookRes.getAirlineID());
            getLegsStmt.setInt(2, bookRes.getFlightNum1());
            legsRs = getLegsStmt.executeQuery();

            while (legsRs.next()) {
                int legNo = legsRs.getInt("LegNo");

                insertIncludesStmt.setInt(1, resrNo);                      // ResrNo
                insertIncludesStmt.setString(2, bookRes.getAirlineID());   // AirlineID
                insertIncludesStmt.setInt(3, bookRes.getFlightNum1());     // FlightNo
                insertIncludesStmt.setInt(4, legNo);                       // LegNo
                insertIncludesStmt.setString(5, departureDate);            // Date

                insertIncludesStmt.executeUpdate();
            }
            legsRs.close();

            // Leg(s) for return flight if Round-Trip
            if (isRoundTrip && bookRes.getFlightNum2() > 0) {

                getLegsStmt.clearParameters();
                getLegsStmt.setString(1, bookRes.getAirlineID());
                getLegsStmt.setInt(2, bookRes.getFlightNum2());
                legsRs = getLegsStmt.executeQuery();

                while (legsRs.next()) {
                    int legNo = legsRs.getInt("LegNo");

                    insertIncludesStmt.clearParameters();
                    insertIncludesStmt.setInt(1, resrNo);
                    insertIncludesStmt.setString(2, bookRes.getAirlineID());
                    insertIncludesStmt.setInt(3, bookRes.getFlightNum2());    // second flight number
                    insertIncludesStmt.setInt(4, legNo);
                    insertIncludesStmt.setString(5, returnDate);

                    insertIncludesStmt.executeUpdate();
                }
                legsRs.close();
            }

            // Insert into ReservationPassenger table
            String insertReservationPassengerSql =
                    "INSERT INTO ReservationPassenger (ResrNo, Id, AccountNo, SeatNo, Class, Meal) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";

            insertReservationPassengerStmt = conn.prepareStatement(insertReservationPassengerSql);
            insertReservationPassengerStmt.setInt(1, resrNo);
            insertReservationPassengerStmt.setInt(2, personId);
            insertReservationPassengerStmt.setInt(3, accountNo);
            insertReservationPassengerStmt.setString(4, bookRes.getSeatNum());
            insertReservationPassengerStmt.setString(5, bookRes.getSeatClass());
            insertReservationPassengerStmt.setString(6, bookRes.getMealPref());

            insertReservationPassengerStmt.executeUpdate();

            // all inserts succeeded
            conn.commit();
            return "success";

        } catch (SQLException | ClassNotFoundException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return "failure";

        } finally {
            // clean up resources
            try {
                if (legsRs != null) legsRs.close();
                if (getLegsStmt != null) getLegsStmt.close();
                if (passengerCheckRs != null) passengerCheckRs.close();
                if (generatedKeys != null) generatedKeys.close();
                if (insertPassengerStmt != null) insertPassengerStmt.close();
                if (checkPassengerStmt != null) checkPassengerStmt.close();
                if (insertReservationPassengerStmt != null) insertReservationPassengerStmt.close();
                if (insertIncludesStmt != null) insertIncludesStmt.close();
                if (insertReservationStmt != null) insertReservationStmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    public String bookMultiCityReservation(BookReservation bookRes) {

        /*
         * The students code to fetch data from the database will be written here
         * Query to book reservations based on bookRes object passed
         * repSSN will be set depending on who booked the reservation
         * Use getters to fetch the data from the object
         * DepartureAirport1, ArrivalAirport1, DepartureAirport2, ArrivalAirport2, Trip1Date, Trip2Date are the attributes to use here
         * The sample code returns "success" by default.
         * You need to handle the database deletion and return "success" or "failure" based on result of the database deletion.
         */

        Connection conn = null;
        PreparedStatement insertReservationStmt = null;
        PreparedStatement insertIncludesStmt = null;
        PreparedStatement insertReservationPassengerStmt = null;
        PreparedStatement checkPassengerStmt = null;
        PreparedStatement insertPassengerStmt = null;
        PreparedStatement getLegsStmt = null;
        ResultSet passengerCheckRs = null;
        ResultSet legsRs = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            //Generate new reservation number
            int resrNo = getNextReservationNumber(conn);

            // Look up account
            int accountNo = getAccountNoFromEmail(conn, bookRes.getPassEmail());
            if (accountNo == -1) {
                System.err.println("Customer not found with email: " + bookRes.getPassEmail());
                conn.rollback();
                return "failure";
            }

            // Get person ID from customer
            int personId = getPersonIdFromAccountNo(conn, accountNo);
            if (personId == -1) {
                System.err.println("Person not found for AccountNo: " + accountNo);
                conn.rollback();
                return "failure";
            }

            // Fare for 2 segments
            int totalLegs = 2;
            double baseFarePerLeg = 150.00;
            double totalBaseFare = baseFarePerLeg * totalLegs;
            double bookingFee = totalBaseFare * 0.10;
            double totalFare = totalBaseFare + bookingFee;

            String resrDate = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            );

            String trip1Date = convertDateFormat(bookRes.getTrip1Date());
            String trip2Date = convertDateFormat(bookRes.getTrip2Date());

            // Insert into Reservation
            String insertReservationSql =
                    "INSERT INTO Reservation (ResrNo, ResrDate, BookingFee, TotalFare, RepSSN, AccountNo) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";

            insertReservationStmt = conn.prepareStatement(insertReservationSql);
            // ResrNo
            insertReservationStmt.setInt(1, resrNo);
            // ResrDate
            insertReservationStmt.setString(2, resrDate);
            // BookingFee
            insertReservationStmt.setDouble(3, bookingFee);
            // TotalFare
            insertReservationStmt.setDouble(4, totalFare);
            // RepSSN (nullable)
            Integer repValue = null;
            if (bookRes.getRepSSN() != null && !bookRes.getRepSSN().isEmpty()) {
                try {
                    int repSSN = Integer.parseInt(bookRes.getRepSSN());
                    if (employeeExists(conn, repSSN)) {
                        repValue = repSSN;
                    } else {
                        System.err.println("Warning: RepSSN " + repSSN +
                                " not found in Employee table. Inserting NULL.");
                    }
                } catch (NumberFormatException nfe) {
                    System.err.println("Warning: RepSSN is not a valid integer: " + bookRes.getRepSSN());
                }
            }

            if (repValue != null) {
                insertReservationStmt.setInt(5, repValue);
            } else {
                insertReservationStmt.setNull(5, java.sql.Types.INTEGER);
            }

            // AccountNo
            insertReservationStmt.setInt(6, accountNo);

            // Execute reservation insert
            int rows = insertReservationStmt.executeUpdate();
            if (rows == 0) {
                conn.rollback();
                return "failure";
            }

            // Ensure Passenger exists
            String checkPassengerSql = "SELECT Id FROM Passenger WHERE Id = ? AND AccountNo = ?";
            checkPassengerStmt = conn.prepareStatement(checkPassengerSql);
            checkPassengerStmt.setInt(1, personId);
            checkPassengerStmt.setInt(2, accountNo);
            passengerCheckRs = checkPassengerStmt.executeQuery();

            if (!passengerCheckRs.next()) {
                String insertPassengerSql = "INSERT INTO Passenger (Id, AccountNo) VALUES (?, ?)";
                insertPassengerStmt = conn.prepareStatement(insertPassengerSql);
                insertPassengerStmt.setInt(1, personId);
                insertPassengerStmt.setInt(2, accountNo);
                insertPassengerStmt.executeUpdate();
            }

            // Insert into Includes
            String getLegsSql = "SELECT LegNo FROM Leg WHERE AirlineID = ? AND FlightNo = ? ORDER BY LegNo";
            String insertIncludesSql =
                    "INSERT INTO Includes (ResrNo, AirlineID, FlightNo, LegNo, Date) VALUES (?, ?, ?, ?, ?)";

            insertIncludesStmt = conn.prepareStatement(insertIncludesSql);
            getLegsStmt = conn.prepareStatement(getLegsSql);

            // TRIP 1
            getLegsStmt.setString(1, bookRes.getAirlineID());
            getLegsStmt.setInt(2, bookRes.getFlightNum1());
            legsRs = getLegsStmt.executeQuery();

            while (legsRs.next()) {
                insertIncludesStmt.setInt(1, resrNo);
                insertIncludesStmt.setString(2, bookRes.getAirlineID());
                insertIncludesStmt.setInt(3, bookRes.getFlightNum1());
                insertIncludesStmt.setInt(4, legsRs.getInt("LegNo"));
                insertIncludesStmt.setString(5, trip1Date);
                insertIncludesStmt.executeUpdate();
            }
            legsRs.close();

            // TRIP 2
            getLegsStmt.clearParameters();
            getLegsStmt.setString(1, bookRes.getAirlineID());
            getLegsStmt.setInt(2, bookRes.getFlightNum2());
            legsRs = getLegsStmt.executeQuery();

            while (legsRs.next()) {
                insertIncludesStmt.clearParameters();
                insertIncludesStmt.setInt(1, resrNo);
                insertIncludesStmt.setString(2, bookRes.getAirlineID());
                insertIncludesStmt.setInt(3, bookRes.getFlightNum2());
                insertIncludesStmt.setInt(4, legsRs.getInt("LegNo"));
                insertIncludesStmt.setString(5, trip2Date);
                insertIncludesStmt.executeUpdate();
            }

            // ReservationPassenger
            String insertReservationPassengerSql =
                    "INSERT INTO ReservationPassenger (ResrNo, Id, AccountNo, SeatNo, Class, Meal) " +
                            "VALUES (?, ?, ?, ?, ?, ?)";

            insertReservationPassengerStmt = conn.prepareStatement(insertReservationPassengerSql);
            insertReservationPassengerStmt.setInt(1, resrNo);
            insertReservationPassengerStmt.setInt(2, personId);
            insertReservationPassengerStmt.setInt(3, accountNo);
            insertReservationPassengerStmt.setString(4, bookRes.getSeatNum());
            insertReservationPassengerStmt.setString(5, bookRes.getSeatClass());
            insertReservationPassengerStmt.setString(6, bookRes.getMealPref());
            insertReservationPassengerStmt.executeUpdate();

            conn.commit();
            return "success";

        } catch (SQLException | ClassNotFoundException e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            e.printStackTrace();
            return "failure";

        } finally {
            try {
                if (legsRs != null) legsRs.close();
                if (getLegsStmt != null) getLegsStmt.close();
                if (passengerCheckRs != null) passengerCheckRs.close();
                if (insertPassengerStmt != null) insertPassengerStmt.close();
                if (checkPassengerStmt != null) checkPassengerStmt.close();
                if (insertReservationPassengerStmt != null) insertReservationPassengerStmt.close();
                if (insertIncludesStmt != null) insertIncludesStmt.close();
                if (insertReservationStmt != null) insertReservationStmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

}