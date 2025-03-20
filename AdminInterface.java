//pe79 Princess Chriscent Eshun
// This class is responsible for displaying the admin interface and loading messages for the logged-in admin.
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

// AdminInterface class to display the admin interface
public class AdminInterface {
    private JFrame frame;
    private JTextArea messageLog;
    private DBManager dbManager;
    private String loggedInUsername; // Store the logged-in admin's username

    // Main method to run the AdminInterface
    public static void main(String[] args) {
        DBManager dbManager = new DBManager(); // Initialise DBManager
        SwingUtilities.invokeLater(() -> new AdminInterface(dbManager, "admin_username")); // Replace with actual username
    }

    public AdminInterface(DBManager dbManager, String username) {
        this.dbManager = dbManager;
        this.loggedInUsername = username;

        // Set up the JFrame
        frame = new JFrame("Admin Interface");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Message Log (Using JTextArea instead of JTextField)
        messageLog = new JTextArea();
        messageLog.setEditable(false);
        frame.add(new JScrollPane(messageLog), BorderLayout.CENTER);

        // Refresh Button
        JButton refreshButton = new JButton("Refresh");
        frame.add(refreshButton, BorderLayout.SOUTH);

        // Action Listener for Refresh Button
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { // Load messages when the button is clicked
                loadMessages();
            }
        });

        frame.setVisible(true);

        // Load messages when the interface is first created
        loadMessages();
    }

    // Method to load messages for the logged-in admin
    private void loadMessages() {
        int adminId = getLoggedInAdminId();
        List<String> messages = dbManager.getMessagesForAdmin(adminId);

        messageLog.setText("");
        for (String message : messages) {
            messageLog.append(message + "\n"); // Append each message to the text area
        }
    }

    // Method to get the ID of the logged-in admin
    private int getLoggedInAdminId() {
        return dbManager.getUserIdByUsername(loggedInUsername);
    }

}
