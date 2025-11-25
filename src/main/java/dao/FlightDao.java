package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Flight;

public class FlightDao {

    public List<Flight> getAllFlights() {
        /* Get list of all flights, code goes here
         */
        List<Flight> flights = new ArrayList<>();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            String sql = "SELECT AirlineID, FlightNo, NoOfSeats, DaysOperating, " +
                    "MinLengthOfStay, MaxLengthOfStay " +
                    "FROM Flight " +
                    "ORDER BY AirlineID, FlightNo";

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Flight flight = new Flight();
                flight.setAirlineID(rs.getString("AirlineID"));
                flight.setFlightNo(rs.getInt("FlightNo"));
                flight.setNumOfSeats(rs.getInt("NoOfSeats"));
                flight.setDaysOperating(rs.getString("DaysOperating"));
                flight.setMinLengthOfStay(rs.getInt("MinLengthOfStay"));
                flight.setMaxLengthOfStay(rs.getInt("MaxLengthOfStay"));
                flights.add(flight);
            }

        } catch (Exception e) {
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

        return flights;
    }

    public List<Flight> mostActiveFlights() {

        /* Get list of most active flights, code goes here
         */

        List<Flight> flights = new ArrayList<>();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Most active = flights with most reservations
            String sql = "SELECT i.AirlineID, i.FlightNo, COUNT(DISTINCT i.ResrNo) AS NumReservations " +
                    "FROM Includes i " +
                    "GROUP BY i.AirlineID, i.FlightNo " +
                    "ORDER BY NumReservations DESC " +
                    "LIMIT 10";

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Flight flight = new Flight();
                flight.setAirlineID(rs.getString("AirlineID"));
                flight.setFlightNo(rs.getInt("FlightNo"));
                flight.setNumReservations(rs.getInt("NumReservations"));
                flights.add(flight);
            }

        } catch (Exception e) {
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

        return flights;
    }

    public List<Flight> getFlightsForAirport(String airport) {

        /*
         * Code here to get flights given an airport
         */

        List<Flight> flights = new ArrayList<>();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Get flights that depart from or arrive at the given airport
            String sql = "SELECT DISTINCT f.AirlineID, f.FlightNo, f.NoOfSeats, f.DaysOperating, " +
                    "f.MinLengthOfStay, f.MaxLengthOfStay " +
                    "FROM Flight f " +
                    "JOIN Leg l ON f.AirlineID = l.AirlineID AND f.FlightNo = l.FlightNo " +
                    "WHERE l.DepAirportID = ? OR l.ArrAirportID = ? " +
                    "ORDER BY f.AirlineID, f.FlightNo";

            ps = conn.prepareStatement(sql);
            ps.setString(1, airport);
            ps.setString(2, airport);
            rs = ps.executeQuery();

            while (rs.next()) {
                Flight flight = new Flight();
                flight.setAirlineID(rs.getString("AirlineID"));
                flight.setFlightNo(rs.getInt("FlightNo"));
                flight.setNumOfSeats(rs.getInt("NoOfSeats"));
                flight.setDaysOperating(rs.getString("DaysOperating"));
                flight.setMinLengthOfStay(rs.getInt("MinLengthOfStay"));
                flight.setMaxLengthOfStay(rs.getInt("MaxLengthOfStay"));
                flights.add(flight);
            }

        } catch (Exception e) {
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

        return flights;
    }

    public List<Flight> getOnTimeFlights() {

        /*
         * Code here to get on-time flights
         * Uses the Status field and ActualDepTime to identify on-time flights
         */

        List<Flight> flights = new ArrayList<>();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Get flights with 'on-time' status OR where actual departure was within 15 minutes
            String sql = "SELECT DISTINCT f.AirlineID, f.FlightNo, f.NoOfSeats, f.DaysOperating, " +
                    "f.MinLengthOfStay, f.MaxLengthOfStay " +
                    "FROM Flight f " +
                    "JOIN Leg l ON f.AirlineID = l.AirlineID AND f.FlightNo = l.FlightNo " +
                    "WHERE l.Status = 'on-time' " +
                    "   OR (l.ActualDepTime IS NOT NULL " +
                    "       AND l.ActualDepTime <= DATE_ADD(l.DepTime, INTERVAL 15 MINUTE)) " +
                    "ORDER BY f.AirlineID, f.FlightNo " +
                    "LIMIT 10";

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Flight flight = new Flight();
                flight.setAirlineID(rs.getString("AirlineID"));
                flight.setFlightNo(rs.getInt("FlightNo"));
                flight.setNumOfSeats(rs.getInt("NoOfSeats"));
                flight.setDaysOperating(rs.getString("DaysOperating"));
                flight.setMinLengthOfStay(rs.getInt("MinLengthOfStay"));
                flight.setMaxLengthOfStay(rs.getInt("MaxLengthOfStay"));
                flights.add(flight);
            }

        } catch (Exception e) {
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

        return flights;
    }

    public List<Flight> getDelayedFlights() {

		/*
		 * Code here to get delayed flights
		 * Uses the Status field and actual times to identify delayed flights
		 */

		List<Flight> flights = new ArrayList<>();

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();

			// Get flights with 'delayed' status OR where actual departure was more than 15 minutes late
			String sql = "SELECT DISTINCT f.AirlineID, f.FlightNo, f.NoOfSeats, f.DaysOperating, " +
					"f.MinLengthOfStay, f.MaxLengthOfStay, " +
					"COUNT(DISTINCT l.LegNo) AS DelayedLegs " +
					"FROM Flight f " +
					"JOIN Leg l ON f.AirlineID = l.AirlineID AND f.FlightNo = l.FlightNo " +
					"WHERE l.Status = 'delayed' " +
					"   OR (l.ActualDepTime IS NOT NULL " +
					"       AND l.ActualDepTime > DATE_ADD(l.DepTime, INTERVAL 15 MINUTE)) " +
					"   OR (l.ActualArrTime IS NOT NULL " +
					"       AND l.ActualArrTime > DATE_ADD(l.ArrTime, INTERVAL 15 MINUTE)) " +
					"GROUP BY f.AirlineID, f.FlightNo, f.NoOfSeats, " +
					"    f.DaysOperating, f.MinLengthOfStay, f.MaxLengthOfStay " +
					"ORDER BY DelayedLegs DESC, f.AirlineID, f.FlightNo " +
					"LIMIT 10";

			ps = conn.prepareStatement(sql);
			rs = ps.executeQuery();

			while (rs.next()) {
				Flight flight = new Flight();
				flight.setAirlineID(rs.getString("AirlineID"));
				flight.setFlightNo(rs.getInt("FlightNo"));
				flight.setNumOfSeats(rs.getInt("NoOfSeats"));
				flight.setDaysOperating(rs.getString("DaysOperating"));
				flight.setMinLengthOfStay(rs.getInt("MinLengthOfStay"));
				flight.setMaxLengthOfStay(rs.getInt("MaxLengthOfStay"));
				flights.add(flight);
			}

		} catch (Exception e) {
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

		return flights;
	}

	public List<Flight> getCustomerFlightSuggestions(int accountNo) {

		/* Get list of suggested flights depending on customer's accountNo passed
		 * Based on customer's frequently used airports, airlines, and routes
		 */

		List<Flight> flights = new ArrayList<>();

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();

			// Get flights based on customer's frequently used airports and airlines
			// consider flights from airlines the customer has used before, routes (city pairs) the customer has traveled,
			// and times the customer has booked each flight
			String sql = "SELECT DISTINCT " +
					"    f.AirlineID, " +
					"    f.FlightNo, " +
					"    f.NoOfSeats, " +
					"    f.DaysOperating, " +
					"    f.MinLengthOfStay, " +
					"    f.MaxLengthOfStay, " +
					"    COUNT(DISTINCT r.ResrNo) AS NumReservations " +
					"FROM Reservation r " +
					"JOIN Includes i ON r.ResrNo = i.ResrNo " +
					"JOIN Flight f ON i.AirlineID = f.AirlineID AND i.FlightNo = f.FlightNo " +
					"JOIN Leg l ON f.AirlineID = l.AirlineID AND f.FlightNo = l.FlightNo " +
					"JOIN Airport dep_airport ON l.DepAirportID = dep_airport.Id " +
					"JOIN Airport arr_airport ON l.ArrAirportID = arr_airport.Id " +
					"WHERE r.AccountNo = ? " +
					"GROUP BY f.AirlineID, f.FlightNo, f.NoOfSeats, f.DaysOperating, " +
					"    f.MinLengthOfStay, f.MaxLengthOfStay " +
					"ORDER BY NumReservations DESC, f.AirlineID, f.FlightNo " +
					"LIMIT 10";

			ps = conn.prepareStatement(sql);
			ps.setInt(1, accountNo);
			rs = ps.executeQuery();

			while (rs.next()) {
				Flight flight = new Flight();
				flight.setAirlineID(rs.getString("AirlineID"));
				flight.setFlightNo(rs.getInt("FlightNo"));
				flight.setNumOfSeats(rs.getInt("NoOfSeats"));
				flight.setDaysOperating(rs.getString("DaysOperating"));
				flight.setMinLengthOfStay(rs.getInt("MinLengthOfStay"));
				flight.setMaxLengthOfStay(rs.getInt("MaxLengthOfStay"));
				flight.setNumReservations(rs.getInt("NumReservations"));
				flights.add(flight);
			}

			// If customer has booking history, get additional suggestions from their preferred airlines
			if (!flights.isEmpty()) {
				rs.close();
				ps.close();

				// Get suggestions from airlines the customer prefers (but hasn't booked yet)
				String airlineSql = "SELECT DISTINCT " +
						"    f.AirlineID, " +
						"    f.FlightNo, " +
						"    f.NoOfSeats, " +
						"    f.DaysOperating, " +
						"    f.MinLengthOfStay, " +
						"    f.MaxLengthOfStay, " +
						"    COUNT(DISTINCT i2.ResrNo) AS NumReservations " +
						"FROM Flight f " +
						"JOIN Includes i2 ON f.AirlineID = i2.AirlineID AND f.FlightNo = i2.FlightNo " +
						"WHERE f.AirlineID IN ( " +
						"    SELECT DISTINCT i.AirlineID " +
						"    FROM Reservation r " +
						"    JOIN Includes i ON r.ResrNo = i.ResrNo " +
						"    WHERE r.AccountNo = ? " +
						") " +
						"AND NOT EXISTS ( " +
						"    SELECT 1 FROM Reservation r2 " +
						"    JOIN Includes i3 ON r2.ResrNo = i3.ResrNo " +
						"    WHERE r2.AccountNo = ? " +
						"    AND i3.AirlineID = f.AirlineID " +
						"    AND i3.FlightNo = f.FlightNo " +
						") " +
						"GROUP BY f.AirlineID, f.FlightNo, f.NoOfSeats, f.DaysOperating, " +
						"    f.MinLengthOfStay, f.MaxLengthOfStay " +
						"ORDER BY NumReservations DESC " +
						"LIMIT 10";

				ps = conn.prepareStatement(airlineSql);
				ps.setInt(1, accountNo);
				ps.setInt(2, accountNo);
				rs = ps.executeQuery();

				while (rs.next() && flights.size() < 20) {
					Flight flight = new Flight();
					flight.setAirlineID(rs.getString("AirlineID"));
					flight.setFlightNo(rs.getInt("FlightNo"));
					flight.setNumOfSeats(rs.getInt("NoOfSeats"));
					flight.setDaysOperating(rs.getString("DaysOperating"));
					flight.setMinLengthOfStay(rs.getInt("MinLengthOfStay"));
					flight.setMaxLengthOfStay(rs.getInt("MaxLengthOfStay"));
					flight.setNumReservations(rs.getInt("NumReservations"));
					flights.add(flight);
				}
			}

			// If no suggestions from customer history, return popular flights (best-selling)
			if (flights.isEmpty()) {
				rs.close();
				ps.close();

				String popularSql = "SELECT f.AirlineID, f.FlightNo, f.NoOfSeats, f.DaysOperating, " +
						"f.MinLengthOfStay, f.MaxLengthOfStay, COUNT(DISTINCT i.ResrNo) AS NumReservations " +
						"FROM Flight f " +
						"JOIN Includes i ON f.AirlineID = i.AirlineID AND f.FlightNo = i.FlightNo " +
						"GROUP BY f.AirlineID, f.FlightNo, f.NoOfSeats, f.DaysOperating, " +
						"f.MinLengthOfStay, f.MaxLengthOfStay " +
						"ORDER BY NumReservations DESC " +
						"LIMIT 10";

				ps = conn.prepareStatement(popularSql);
				rs = ps.executeQuery();

				while (rs.next()) {
					Flight flight = new Flight();
					flight.setAirlineID(rs.getString("AirlineID"));
					flight.setFlightNo(rs.getInt("FlightNo"));
					flight.setNumOfSeats(rs.getInt("NoOfSeats"));
					flight.setDaysOperating(rs.getString("DaysOperating"));
					flight.setMinLengthOfStay(rs.getInt("MinLengthOfStay"));
					flight.setMaxLengthOfStay(rs.getInt("MaxLengthOfStay"));
					flight.setNumReservations(rs.getInt("NumReservations"));
					flights.add(flight);
				}
			}

		} catch (Exception e) {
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

		return flights;
	}

    public List<Flight> getBestSellingFlights() {

        /* Get list of best selling flights
         */

        List<Flight> flights = new ArrayList<>();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Best selling flights = flights with most reservations
            String sql = "SELECT f.AirlineID, f.FlightNo, f.NoOfSeats, f.DaysOperating, " +
                    "f.MinLengthOfStay, f.MaxLengthOfStay, COUNT(DISTINCT i.ResrNo) AS NumReservations " +
                    "FROM Flight f " +
                    "JOIN Includes i ON f.AirlineID = i.AirlineID AND f.FlightNo = i.FlightNo " +
                    "GROUP BY f.AirlineID, f.FlightNo, f.NoOfSeats, f.DaysOperating, " +
                    "f.MinLengthOfStay, f.MaxLengthOfStay " +
                    "ORDER BY NumReservations DESC " +
                    "LIMIT 5";

            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Flight flight = new Flight();
                flight.setAirlineID(rs.getString("AirlineID"));
                flight.setFlightNo(rs.getInt("FlightNo"));
                flight.setNumOfSeats(rs.getInt("NoOfSeats"));
                flight.setDaysOperating(rs.getString("DaysOperating"));
                flight.setMinLengthOfStay(rs.getInt("MinLengthOfStay"));
                flight.setMaxLengthOfStay(rs.getInt("MaxLengthOfStay"));
                flight.setNumReservations(rs.getInt("NumReservations"));
                flights.add(flight);
            }

        } catch (Exception e) {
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

        return flights;
    }
}
