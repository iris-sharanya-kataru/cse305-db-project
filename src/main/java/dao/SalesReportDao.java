package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.SalesReport;

public class SalesReportDao {

    public List<SalesReport> getSalesReport(String month, String year) {

        List<SalesReport> sales = new ArrayList<SalesReport>();

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT r.ResrNo, r.ResrDate, r.TotalFare, r.BookingFee, " +
                    "r.RepSSN, p.FirstName, p.LastName " +
                    "FROM Reservation r " +
                    "LEFT JOIN Employee e ON r.RepSSN = e.SSN " +
                    "LEFT JOIN Person p ON e.Id = p.Id " +
                    "WHERE MONTH(r.ResrDate) = ? AND YEAR(r.ResrDate) = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(month));
            ps.setInt(2, Integer.parseInt(year));

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                SalesReport sale = new SalesReport();

                sale.setResrNo(rs.getInt("ResrNo"));
                sale.setResrDate(rs.getString("ResrDate"));
                sale.setTotalFare(rs.getDouble("TotalFare"));
                sale.setBookingFee(rs.getDouble("BookingFee"));

                // Handle NULL RepSSN
                Object repSSN = rs.getObject("RepSSN");
                sale.setRepSSN(repSSN != null ? repSSN.toString() : "N/A");

                sale.setFirstName(rs.getString("FirstName") != null ? rs.getString("FirstName") : "N/A");
                sale.setLastName(rs.getString("LastName") != null ? rs.getString("LastName") : "N/A");

                sales.add(sale);
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return sales;
    }
}
