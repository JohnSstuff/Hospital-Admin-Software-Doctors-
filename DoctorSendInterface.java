// Princess Chriscent Eshun pe79
// This class is responsible for displaying the doctor send message interface and sending messages to the admin.
import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//Pe79 Princess Chriscent Eshun
//Doctors select an admin/receptionist to send a message to.
// The system verifies if the recipient exists in the database.
// The message is stored in the database using DBManager.
// Admins can later view messages using AdminInterface.
public class DoctorSendInterface {
    private JFrame frame;
    private JTextField recipientInput;
    private JTextArea messageInput;
    private JTextArea logArea;
    private DBManager dbManager;
    private String loggedInUsername;

    // Main method to run the interface
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DBManager dbManager = new DBManager();
            new DoctorSendInterface(dbManager, "doctor_username"); // Replace with actual doctor username
        });
    }

    // Constructor
    public DoctorSendInterface(DBManager dbManager, String username) {
        this.dbManager = dbManager;
        this.loggedInUsername = username;

        // Initialise JFrame
        frame = new JFrame("Doctor Send Message Portal");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(6, 2));

        // Recipient Input
        recipientInput = new JTextField();
        frame.add(new JLabel("Enter Admin Username: "));
        frame.add(recipientInput);

        // Message Input
        messageInput = new JTextArea();
        frame.add(new JLabel("Enter Message: "));
        frame.add(new JScrollPane(messageInput));

        // Send Button
        JButton sendButton = new JButton("Send Message");
        frame.add(sendButton);

        // Log Area
        logArea = new JTextArea();
        logArea.setEditable(false);
        frame.add(new JScrollPane(logArea));

        // Action Listener for Send Button
        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        // Set the visibility of the frame to true
        frame.setVisible(true);
    }

    // Method to send a message to the admin
    public void sendMessage() {
        String recipientUsername = recipientInput.getText().trim();
        String message = messageInput.getText().trim();

        if (recipientUsername.isEmpty() || message.isEmpty()) {
            logArea.append("Error: Please enter a recipient and a message.\n");
            return;
        }

        // Get sender's ID dynamically from the database
        int senderId = getLoggedInDoctorId();

        if (senderId == -1) {
            logArea.append("Error: Failed to fetch logged-in doctor's ID.\n");
            return;
        }

        // Get recipient ID from the database
        int receiverId = dbManager.getUserIdByUsername(recipientUsername);

        if (receiverId == -1) {
            logArea.append("Error: Admin not found. Please enter a valid username.\n");
            return;
        }

        // Store the message in the database
        boolean success = dbManager.addMessage(senderId, receiverId, message);

        if (success) {
            logArea.append("Message successfully sent to " + recipientUsername + ".\n");
            messageInput.setText(""); // Clear the message field after sending
        } else {
            logArea.append("Error sending message. Please try again.\n");
        }
    }

    // Get the ID of the logged-in doctor
    private int getLoggedInDoctorId() {
        int userId = dbManager.getUserIdByUsername(loggedInUsername);
        if (userId == -1) {
            System.out.println("Error: Doctor not found. Username: " + loggedInUsername);
            return -1;
        }

        int doctorId = dbManager.getDoctorIdByUserId(userId);
        if (doctorId == -1) {
            System.out.println("Error: Doctor ID not found for User ID: " + userId);
            return -1;
        }

        return doctorId;
    }
}
