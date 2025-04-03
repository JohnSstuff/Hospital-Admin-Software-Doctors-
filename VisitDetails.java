//author gt314

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VisitDetails {
    private final Connection conn;

    public VisitDetails(Connection conn) {
        this.conn = conn;
    }

    public boolean addVisit(int bookingId, int patientId, int doctorId, String visitDate, String notes, String prescription) {
        String query = "INSERT INTO visit_details (booking_id, patient_id, doctor_id, visit_date, notes, prescription) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, bookingId);
            stmt.setInt(2, patientId);
            stmt.setInt(3, doctorId);
            stmt.setString(4, visitDate);
            stmt.setString(5, notes);
            stmt.setString(6, prescription);;

            int rowAffected = stmt.executeUpdate();
            return rowAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<String[]> getVisitsForPatient(int patientId) {
    List<String[]> visitList = new ArrayList<>();
        String query = "SELECT visit_id, booking_id, doctor_id, visit_date, notes, prescription FROM visit_details WHERE patient_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String visitId= String.valueOf(rs.getInt("visit_id"));
                String bookingId = String.valueOf(rs.getInt("booking_id"));
                String doctorId= String.valueOf(rs.getInt("doctor_id"));
                String visitDate = rs.getString("visit_date");
                String notes = rs.getString("notes");
                String prescription = rs.getString("prescription");

                visitList.add(new String[]{visitId, bookingId, doctorId, visitDate, notes, prescription});
            }
    } catch (SQLException e) {
        e.printStackTrace();
    }
        return visitList;
    }
}

