// Authors: Princess Chriscent Eshun pe79, Christopher Lau cl686 , John Stone js2377
import java.sql.*;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Date;

public class DBManager {
    private Connection connection;
    private Statement statement;

    private ResultSet resultSet;

    // connects to the db
    public DBManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/clinicdb?useSSL=false&allowPublicKeyRetrieval=true",
                    "root",
                    "GundaM988280504!"
            );
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Error connecting to the database!");
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return connection;
    }

    public void closeConnection() {
        try {
            if (connection != null) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // db connection test
    public void testConnect() {
        try {
            if (connection != null) {
                System.out.println("Database connected successfully!");
            } else {
                System.out.println("Database connection failed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // fetches the users login details cl686
    public HashMap<Integer, String> getLogins() {
        HashMap<Integer, String> logins = new HashMap<>();
        try {
            resultSet = statement.executeQuery("SELECT id, username FROM users");
            while (resultSet.next()) {
                logins.put(resultSet.getInt("id"), resultSet.getString("username"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return logins;
    }

    // inserts the user to the db cl686
    public void addUser(String username, String password, String role, String fullName, String email, String phone) {
        try {
            // checks if the username is already in use
            String checkQuery = "SELECT COUNT(*) FROM users WHERE username = ?";
            PreparedStatement checkStmt = connection.prepareStatement(checkQuery);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                System.out.println("User already exists: " + username);
                return;
            }

            // inserts the user into the db if the username is not being used cl686
            String query = "INSERT INTO users (username, password, role, full_name, email, phone) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            preparedStatement.setString(3, role);
            preparedStatement.setString(4, fullName);
            preparedStatement.setString(5, email);
            preparedStatement.setString(6, phone);
            preparedStatement.executeUpdate();
            System.out.println("User added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // inserts the doctor into the db cl686
    public void addDoctor(int userId, String specialization, String availability) {
        try {
            // checks if the doctor already exists cl686
            String checkQuery = "SELECT COUNT(*) FROM doctors WHERE user_id = ?";
            PreparedStatement checkStmt = connection.prepareStatement(checkQuery);
            checkStmt.setInt(1, userId);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                System.out.println("Doctor already exists for user_id: " + userId);
                return;
            }

            // inserts the doctor if not in use cl686
            String query = "INSERT INTO doctors (user_id, specialization, availability) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, userId);
            preparedStatement.setString(2, specialization);
            preparedStatement.setString(3, availability);
            preparedStatement.executeUpdate();
            System.out.println("Doctor added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // inserts paitient into the db cl686
    public void addPatient(int userId, Date dateOfBirth, String medicalHistory) {
        try {
            // checks if the paitient is alr in the db
            String checkQuery = "SELECT COUNT(*) FROM patients WHERE user_id = ?";
            PreparedStatement checkStmt = connection.prepareStatement(checkQuery);
            checkStmt.setInt(1, userId);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                System.out.println("Patient already exists for user_id: " + userId);
                return;
            }

            // if they are not they are insterted into the db cl686
            String query = "INSERT INTO patients (user_id, date_of_birth, medical_history) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, userId);
            preparedStatement.setDate(2, dateOfBirth);
            preparedStatement.setString(3, medicalHistory);
            preparedStatement.executeUpdate();
            System.out.println("Patient added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    // inserts bookings cl686
    public void addBooking(int userId, int doctorId, Timestamp appointmentDate, String status) {
        try {
            // gets the paitient by using their id
            String getPatientIdQuery = "SELECT id FROM patients WHERE user_id = ?";
            PreparedStatement checkStmt = connection.prepareStatement(getPatientIdQuery);
            checkStmt.setInt(1, userId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                System.out.println("Cannot add booking: No patient found for user_id " + userId);
                return;
            }

            int patientId = rs.getInt("id");

            // inserts booking with the correct id
            String query = "INSERT INTO bookings (patient_id, doctor_id, appointment_date, status) VALUES (?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, patientId);
            preparedStatement.setInt(2, doctorId);
            preparedStatement.setTimestamp(3, appointmentDate);
            preparedStatement.setString(4, status);
            preparedStatement.executeUpdate();
            System.out.println("Booking added successfully for patient_id: " + patientId);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    //pe79
    public boolean addMessage(int senderId, int receiverId, String message) {
        try {
            String query = "INSERT INTO messages (sender_id, receiver_id, message) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, senderId);
            preparedStatement.setInt(2, receiverId);
            preparedStatement.setString(3, message);
            preparedStatement.executeUpdate();
            System.out.println("Message sent successfully!");
            return true; // Return success
        } catch (Exception e) {
            e.printStackTrace();
            return false; // Return failure
        }
    }

    // Method to retrieve messages sent to an admin
    public List<String> getMessagesForAdmin(int adminId) {
        List<String> messages = new ArrayList<>();
        try {
            String query = "SELECT sender_id, message, timestamp FROM messages WHERE receiver_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, adminId);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int senderId = resultSet.getInt("sender_id");
                String message = resultSet.getString("message");
                Timestamp timestamp = resultSet.getTimestamp("timestamp");
                messages.add("From Doctor " + senderId + " at " + timestamp + ": " + message);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return messages;
    }

    //added by js2377. This is to grab the data the patient data from the db to transfer their info to the JTable created in
    //PatientsGUI.
    //method to get the patients information from the database
    //Will help with the showPatients functionality
    public List<String[]> getPatients() {
        List<String[]> patients = new ArrayList<>();
        String query = "SELECT user_id, date_of_birth, medical_history FROM patients";

        try(PreparedStatement stmt = connection.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery(query);
            while(rs.next())
            {
                String[] row =
                        {
                                rs.getString("user_id"),
                                rs.getString("date_of_birth"),
                                rs.getString("medical_history")
                        };
                patients.add(row);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return patients;
    }


    // **NEW**: Log User Access
    public void logAccess(String username, String role) {
        try {
            String query = "INSERT INTO access_logs (username, role) VALUES (?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, role);
            preparedStatement.executeUpdate();
            System.out.println("Access logged for user: " + username);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Close Connection

    // Main method to test DB connection
    public static void main(String[] args) {
        DBManager dbManager = new DBManager();
        dbManager.testConnect();

        // Example Usage
        dbManager.addUser("johndoe", "securepassword", "doctor", "John Doe", "johndoe@example.com", "123456789");
        dbManager.addDoctor(1, "Cardiology", "Monday - Friday, 9 AM - 5 PM");
        dbManager.addPatient(2, Date.valueOf("1985-07-12"), "No known allergies");
        dbManager.addBooking(2, 1, Timestamp.valueOf("2025-03-15 14:00:00"), "scheduled");
        dbManager.addMessage(1, 2, "Hello! Your appointment is confirmed.");

        // Log user access
        dbManager.logAccess("johndoe", "doctor");

        dbManager.closeConnection();
    }
    //pe79, gets the role of the user
    public String getUserRole(String username, String password) {
        String role = null;
        try {
            String query = "SELECT role FROM users WHERE username = ? AND password = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                role = resultSet.getString("role");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return role;
    }
    //pe79, gets the user id by username
    public int getUserIdByUsername(String username) {
        int userId = -1; // Default if user not found
        try {
            String query = "SELECT id FROM users WHERE username = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, username);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                userId = resultSet.getInt("id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userId;
    }

    //cl86, gets passwords for authentication class
    public String getPassword(String username) {
        String password = null;
        String query = "SELECT password FROM users WHERE username = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    password = rs.getString("password");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return password;
    }

    //pe79, gets the doctor id by user id
    //For Message sending
    public int getDoctorIdByUserId(int userId) {
        int doctorId = -1; // Default if doctor not found
        try {
            String query = "SELECT id FROM doctors WHERE user_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, userId);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                doctorId = resultSet.getInt("id");
            }else {
                System.out.println("Doctor ID not found." + userId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return doctorId;
    }
        //pe79, gets the doctor id by user id
    /**
     * Retrieves a Doctor object from the database using a user ID.
     * Returns null if no matching doctor is found.
     *
     * @param userId the user ID of the doctor
     * @return Doctor object or null
     */
    public Doctor getDoctorByUserIdFull(int userId) {
        Doctor doctor = null;

        try {
            String query = "SELECT * FROM doctors WHERE user_id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, userId);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                int doctorId = resultSet.getInt("doctor_id");
                String firstName = resultSet.getString("first_name");
                String surname = resultSet.getString("surname");
                int phoneNo = resultSet.getInt("phone_no");
                String email = resultSet.getString("email_address");
                String specialisation = resultSet.getString("specialization");
                String availability = resultSet.getString("availability");

                doctor = new Doctor(doctorId, userId, firstName, surname, phoneNo, email, specialisation, availability);
            } else {
                System.out.println("No doctor found for user_id: " + userId);
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctor;
    }


    //cl686
    public void updateVisitDetailsAndPrescription(int bookingId, String visitDetails, String prescription) {
        String query = "UPDATE bookings SET visit_details = ?, prescription = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, visitDetails);
            stmt.setString(2, prescription);
            stmt.setInt(3, bookingId);
            int updated = stmt.executeUpdate();

            if (updated > 0) {
                System.out.println("Visit details and prescription updated for booking ID: " + bookingId);
                // you are able to send messages if u would like to.
            } else {
                System.out.println("No booking found with ID: " + bookingId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
