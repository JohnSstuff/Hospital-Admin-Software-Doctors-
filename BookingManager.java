//cl686

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class BookingManager {
    private final DBManager dbManager;

    public BookingManager(DBManager dbManager) {
        this.dbManager = dbManager;
    }

    public List<Map<String, Object>> getBookingsForDoctor(String doctorId, int month, int year) {
        List<Map<String, Object>> bookings = new ArrayList<>();

        // checks for the vaild months
        if (month < 1 || month > 12) {
            return bookings; // returns bookings and will show nothing for invalid months
        }

        String query = "SELECT * FROM bookings WHERE doctor_id = ? AND MONTH(appointment_date) = ? AND YEAR(appointment_date) = ?";


        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, doctorId);
            stmt.setInt(2, month);
            stmt.setInt(3, year);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Map<String, Object> booking = new HashMap<>();
                booking.put("id", rs.getInt("id"));
                booking.put("doctor_id", rs.getInt("doctor_id"));
                booking.put("patient_id", rs.getString("patient_id"));
                booking.put("appointment_date", rs.getDate("appointment_date"));
                booking.put("status", rs.getString("status"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bookings;
    }
    public void updateVisitDetailsAndPrescription(int bookingId, String visitDetails, String prescription) {
        String query = "UPDATE bookings SET visit_details = ?, prescription = ? WHERE id = ?";

        try (Connection conn = dbManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, visitDetails);
            stmt.setString(2, prescription);
            stmt.setInt(3, bookingId);

            int rowsUpdated = stmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println(" Booking updated with visit details and prescription.");

                // you should be able to send a message
                // should also be able to call dbmanager.
            } else {
                System.out.println("No booking found with the provided ID.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}