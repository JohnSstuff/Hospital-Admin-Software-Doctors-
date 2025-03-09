//Author: Princess Chriscent Eshun pe79

package demo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * The Authorisation class provides a simple graphical user interface (GUI)
 * for user authentication. It connects to a database via DBManager
 * to verify user credentials and display appropriate messages.
 */
public class Authorisation {
    /**
     * Main method - starts the application.
     */
    public static void main(String[] args) {
        // Ensures the GUI runs on the Event Dispatch Thread (EDT) for better performance
        SwingUtilities.invokeLater(Authorisation::new);
    }
    private JFrame frame; // The main window for the application
    private JTextField usernameInput; // Input field where the user enters their username
    private JPasswordField passwordField; // Input field for the password (masked for security)
    private JTextArea logArea; // Displays feedback messages to the user
    private DBManager dbManager; // Handles database interactions such as user authentication

    /**
     * Constructor - sets up the graphical user interface (GUI)
     * and establishes a connection to the database.
     */
    public Authorisation() {
        dbManager = new DBManager(); // Initialises the database manager

        // Creates the main application window
        frame = new JFrame("Authorisation System");
        frame.setSize(500, 500); // Sets the window size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Ensures the program exits when the window is closed
        frame.setLayout(new GridLayout(10, 10)); // Uses a grid layout (though 10x10 may not be ideal)

        // Input fields for username and password
        usernameInput = new JTextField();
        passwordField = new JPasswordField();

        // Login button for submitting credentials
        JButton loginButton = new JButton("Login");

        // A text area for displaying messages (e.g., login success or failure)
        logArea = new JTextArea();
        logArea.setEditable(false); // Prevents the user from modifying the log area

        // Adds UI components to the frame in a sequential manner
        frame.add(new JLabel("Username:")); // Label for username input
        frame.add(usernameInput);
        frame.add(new JLabel("Password:")); // Label for password input
        frame.add(passwordField);
        frame.add(loginButton); // Login button
        frame.add(new JScrollPane(logArea)); // Log area wrapped in a scroll pane

        // Adds an event listener to the login button to handle authentication when clicked
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authoriseUser(); // Calls the method to check login credentials
            }
        });

        frame.setVisible(true); // Displays the GUI to the user
    }

    /**
     * Handles user authentication by checking the provided credentials
     * against the database.
     */
    private void authoriseUser() {
        String username = usernameInput.getText(); // Retrieves the entered username
        String password = new String(passwordField.getPassword()); // Retrieves the entered password

        // Queries the database for the user's role using their credentials
        String role = dbManager.getUserRole(username, password);

        if (role != null) {
            // If the login is successful, display a welcome message along with the user's role
            logArea.append("Welcome, " + username + "! Role: " + role + "\n");
            dbManager.logAccess(username, role); // Logs the successful login attempt in the database
        } else {
            // If the credentials are incorrect, inform the user
            logArea.append("Unauthorised access or invalid credentials.\n");
        }
    }

}
