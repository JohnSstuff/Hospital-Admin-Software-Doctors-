// Astrid Ngodji an589
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DoctorPatients {

    private final Connection conn;

    // Constructor to initialize the connection
    public DoctorPatients(Connection conn) {
        this.conn = conn;
    }

    public List<String[]> getAllPatients() {
        List<String[]> patientList = new ArrayList<>();
        String query = "SELECT patient_id, full_name, phone_number, date_of_birth, medical_history, doctor_id FROM patients";

        // Ensure the connection is not null
        if (conn == null) {
            throw new IllegalStateException("Database connection not initialized.");
        }

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                // Retrieve all relevant patient information
                String patientId = String.valueOf(rs.getInt("patient_id"));
                String fullName = rs.getString("full_name");
                String phone = rs.getString("phone_number");
                String dob = rs.getString("date_of_birth");
                String medicalHistory = rs.getString("medical_history");
                String doctorId = String.valueOf(rs.getInt("doctor_id"));

                // Add to the list as an array of strings
                patientList.add(new String[]{patientId, fullName, phone, dob, medicalHistory, doctorId});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patientList;
    }

}
