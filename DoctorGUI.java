//Astrid Ngodji an589
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.List;


public class DoctorGUI {
    private JFrame frame;
    private JTextField patientNameInput;
    private JTextField bookingIdInput;
    private JTextField doctorIdInput;
    private JTextArea visitDetailsArea;
    private JTextArea prescriptionArea;
    private JLabel saveStatusLabel;
    private DBManager dbManager; // Handles database interactions such as user authentication
    private VisitDetails visitDetails;


    public DoctorGUI() {
        try {
            DBManager dbManager = new DBManager();
            visitDetails = new VisitDetails(dbManager.getConnection());
            setupGUI(); // Call the method to set up your GUI components
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void setupGUI() {
        // Create the main window
        frame = new JFrame("Doctor Visit System");
        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(5, 2));

        patientNameInput = new JTextField();
        bookingIdInput = new JTextField();
        doctorIdInput = new JTextField();
        visitDetailsArea = new JTextArea();
        prescriptionArea = new JTextArea();
        saveStatusLabel = new JLabel("");
        saveStatusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        inputPanel.add(new JLabel("Patient Name:"));
        inputPanel.add(patientNameInput);
        inputPanel.add(new JLabel("Booking ID:"));
        inputPanel.add(bookingIdInput);
        inputPanel.add(new JLabel("Doctor ID:"));
        inputPanel.add(doctorIdInput);
        inputPanel.add(new JLabel("Visit Details:"));
        inputPanel.add(new JScrollPane(visitDetailsArea));
        inputPanel.add(new JLabel("Prescription:"));
        inputPanel.add(new JScrollPane(prescriptionArea));

        frame.add(inputPanel, BorderLayout.CENTER);

        // Save Button
        JButton saveButton = new JButton("Save and Send Confirmation");
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveAndSendConfirmation();
            }
        });

        frame.add(saveButton, BorderLayout.NORTH);
        frame.add(saveStatusLabel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void saveAndSendConfirmation() {
        try {
            // Collect input data
            String patientName = patientNameInput.getText();
            int bookingId = Integer.parseInt(bookingIdInput.getText());
            int doctorId = Integer.parseInt(doctorIdInput.getText());
            String visitDate = java.time.LocalDate.now().toString(); // Current date
            String notes = visitDetailsArea.getText();
            String prescription = prescriptionArea.getText();

            // Save to the database
            boolean saved = visitDetails.addVisit(bookingId, 0, doctorId, visitDate, notes, prescription);

            if (saved) {
                // Success status
                saveStatusLabel.setText("Saved successfully!");
                saveStatusLabel.setForeground(Color.GREEN);

                // Simulated confirmations
                JOptionPane.showMessageDialog(frame,
                        "Confirmation sent to patient:\nNotes: " + notes + "\nPrescription: " + prescription,
                        "Patient Confirmation", JOptionPane.INFORMATION_MESSAGE);

                JOptionPane.showMessageDialog(frame,
                        "Confirmation sent to doctor:\nPatient: " + patientName + "\nNotes: " + notes +
                                "\nPrescription: " + prescription,
                        "Doctor Confirmation", JOptionPane.INFORMATION_MESSAGE);

                // Clear input fields
                patientNameInput.setText("");
                bookingIdInput.setText("");
                doctorIdInput.setText("");
                visitDetailsArea.setText("");
                prescriptionArea.setText("");
            } else {
                // Error status
                saveStatusLabel.setText("Error saving details!");
                saveStatusLabel.setForeground(Color.RED);
            }
        } catch (Exception e) {
            saveStatusLabel.setText("Error: Invalid input!");
            saveStatusLabel.setForeground(Color.RED);
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(DoctorGUI::new);
    }

}