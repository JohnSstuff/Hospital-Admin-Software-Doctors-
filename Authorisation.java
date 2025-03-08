package demo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Authorisation {
    private JFrame frame;
    private JTextField usernameInput;
    private JPasswordField passwordField;
    private JTextArea logArea;
    private DBManager dbManager; // Reference to DBManager

    public Authorisation() {
        dbManager = new DBManager(); // Initialise DBManager

        frame = new JFrame("Authorisation System");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(10, 10));

        usernameInput = new JTextField();
        passwordField = new JPasswordField();
        JButton loginButton = new JButton("Login");
        logArea = new JTextArea();
        logArea.setEditable(false);

        frame.add(new JLabel("Username:"));
        frame.add(usernameInput);
        frame.add(new JLabel("Password:"));
        frame.add(passwordField);
        frame.add(loginButton);
        frame.add(new JScrollPane(logArea));

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authoriseUser();
            }
        });

        frame.setVisible(true);
    }

    private void authoriseUser() {
        String username = usernameInput.getText();
        String password = new String(passwordField.getPassword());

        String role = dbManager.getUserRole(username, password); // Get role from DBManager
        if (role != null) {
            logArea.append("Welcome, " + username + "! Role: " + role + "\n");
            dbManager.logAccess(username, role); // Log acess in DB
        } else {
            logArea.append("Unauthorised access or invalid credentials.\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Authorisation::new);
    }
}
