package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Auctions;

public class AuctionsDao {

    public List<Auctions> getLatestBid(int AccountNo, String AirlineID, int FlightNo, String SeatClass) {

        List<Auctions> auctions = new ArrayList<Auctions>();

        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/cse305", "root", "Password!");

            String sql = "SELECT * FROM Auctions " +
                    "WHERE AirlineID = ? AND FlightNo = ? AND Class = ? " +
                    "ORDER BY Date DESC LIMIT 1";


            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, AirlineID);
            ps.setInt(2, FlightNo);
            ps.setString(3, SeatClass);


            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Auctions auction = new Auctions();

                auction.setAccountNo(rs.getInt("AccountNo"));
                auction.setAirlineID(rs.getString("AirlineID"));
                auction.setFlightNo(rs.getInt("FlightNo"));
                auction.setSeatClass(rs.getString("Class"));
                auction.setDate(rs.getString("Date"));
                auction.setNYOP(rs.getDouble("NYOP"));
                auction.setAccepted(rs.getBoolean("Accepted"));

                auctions.add(auction);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return auctions;
    }

    public List<Auctions> getAllBids(int AccountNo, String AirlineID, int FlightNo, String SeatClass) {

        List<Auctions> auctions = new ArrayList<Auctions>();

        try {
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/cse305", "root", "Password!");

            String sql = "SELECT * FROM Auctions " +
                    "WHERE AirlineID = ? AND FlightNo = ? AND Class = ? " +
                    "ORDER BY Date DESC";


            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, AirlineID);
            ps.setInt(2, FlightNo);
            ps.setString(3, SeatClass);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Auctions auction = new Auctions();

                auction.setAccountNo(rs.getInt("AccountNo"));
                auction.setAirlineID(rs.getString("AirlineID"));
                auction.setFlightNo(rs.getInt("FlightNo"));
                auction.setSeatClass(rs.getString("Class"));
                auction.setDate(rs.getString("Date"));
                auction.setNYOP(rs.getDouble("NYOP"));
                auction.setAccepted(rs.getBoolean("Accepted"));

                auctions.add(auction);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return auctions;
    }
}
