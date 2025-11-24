package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import dao.DBConnection;
import model.Itinerary;

public class ItineraryDao {

    public List<Itinerary> getItineraryForReservation(int resrNo) {
        /*
         * Code to fetch itinerary from resrNo goes here
         */

        // list that will be returned to the servlet/JSP.
        List<Itinerary> its = new ArrayList<Itinerary>();


        //  which flight(s)/leg(s) belong to this reservation.
        //  Leg tells us departure/arrival airports and times for each leg.
        //
        String sql =
                "SELECT i.ResrNo, i.AirlineID, i.FlightNo, i.LegNo, " +
                        "       l.DepTime, l.ArrTime, " +
                        "       l.DepAirportID AS Departure, " +
                        "       l.ArrAirportID AS Arrival " +
                        "FROM Includes i " +
                        "JOIN Leg l ON i.AirlineID = l.AirlineID " +
                        "          AND i.FlightNo = l.FlightNo " +
                        "          AND i.LegNo = l.LegNo " +
                        "WHERE i.ResrNo = ? " +
                        "ORDER BY i.Date, i.LegNo";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Bind the reservation number parameter (? in the SQL above)
            ps.setInt(1, resrNo);

            try (ResultSet rs = ps.executeQuery()) {
                // Each row in the ResultSet corresponds to ONE leg of the itinerary.
                while (rs.next()) {
                    Itinerary it = new Itinerary();

                    // Set the basic identifying information
                    it.setResrNo(rs.getInt("ResrNo"));
                    it.setAirlineID(rs.getString("AirlineID"));
                    it.setFlightNo(rs.getInt("FlightNo"));

                    // Departure and Arrival are airport codes (e.g., JFK, LAX)
                    it.setDeparture(rs.getString("Departure"));
                    it.setArrival(rs.getString("Arrival"));

                    // DepTime and ArrTime are times from the Leg table.
                    // We read them as strings so they match the Itinerary model.
                    it.setDepTime(rs.getString("DepTime"));
                    it.setArrTime(rs.getString("ArrTime"));

                    // Add this leg to the list
                    its.add(it);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        /* Sample data ends */

        return its;
    }
}
