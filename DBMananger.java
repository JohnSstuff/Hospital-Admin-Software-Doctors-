package demo;
import java.sql.*;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

//Princess Chriscent Eshun pe79
// John Stone js2377
//Christopher Lau cl686
public class DBManager {
    private Connection connection;
    private Statement statement;
    private ResultSet resultSet;

    // Database Connection Constructor
    public DBManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/pe79", "root", "password");
            statement = connection.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Test Database Connection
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

    // Fetch User Logins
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

    // Insert User
    public void addUser(String username, String password, String role, String fullName, String email, String phone) {
        try {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Doctor
    public void addDoctor(int userId, String specialization, String availability) {
        try {
            String query = "INSERT INTO doctors (user_id, specialization, availability) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, userId);
            preparedStatement.setString(2, specialization);
            preparedStatement.setString(3, availability);
            preparedStatement.executeUpdate();
            System.out.println("Doctor added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Patient
    public void addPatient(int userId, Date dateOfBirth, String medicalHistory) {
        try {
            String query = "INSERT INTO patients (user_id, date_of_birth, medical_history) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, userId);
            preparedStatement.setDate(2, dateOfBirth);
            preparedStatement.setString(3, medicalHistory);
            preparedStatement.executeUpdate();
            System.out.println("Patient added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Booking (Appointment)
    public void addBooking(int patientId, int doctorId, Timestamp appointmentDate, String status) {
        try {
            String query = "INSERT INTO bookings (patient_id, doctor_id, appointment_date, status) VALUES (?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, patientId);
            preparedStatement.setInt(2, doctorId);
            preparedStatement.setTimestamp(3, appointmentDate);
            preparedStatement.setString(4, status);
            preparedStatement.executeUpdate();
            System.out.println("Booking added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Message
    public void addMessage(int senderId, int receiverId, String message) {
        try {
            String query = "INSERT INTO messages (sender_id, receiver_id, message) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, senderId);
            preparedStatement.setInt(2, receiverId);
            preparedStatement.setString(3, message);
            preparedStatement.executeUpdate();
            System.out.println("Message sent successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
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
    public void closeConnection() {
        try {
            if (connection != null) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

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

    public String getUserRole(String username, String password) {
        String role = "invalid"; // Default response if authentication fails
        try {
            String query = "SELECT role FROM users WHERE username = ? AND password = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                role = resultSet.getString("role");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return role;
    }

}
