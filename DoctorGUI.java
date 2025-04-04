//Astrid Ngodji an589
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class DoctorGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(DoctorGUI::new);
    }

    private JFrame frame;
    private JTextField patientNameInput;
    private JTextArea visitDetailsArea;
    private JTextArea prescriptionArea;
    private JLabel saveStatusLabel;
    private DBManager dbManager;

    
    public DoctorGUI() {
        dbManager = new DBManager(); // Initialize the database manager

        // Create the main application window
        frame = new JFrame("Doctor Visit System");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Create input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2));

        patientNameInput = new JTextField();
        visitDetailsArea = new JTextArea();
        prescriptionArea = new JTextArea();

        inputPanel.add(new JLabel("Patient Name:"));
        inputPanel.add(patientNameInput);
        inputPanel.add(new JLabel("Visit Details:"));
        inputPanel.add(new JScrollPane(visitDetailsArea));
        inputPanel.add(new JLabel("Prescription:"));
        inputPanel.add(new JScrollPane(prescriptionArea));

        // Add input panel to frame
        frame.add(inputPanel, BorderLayout.CENTER);

        // Add a save confirmation label (initially invisible)
        saveStatusLabel = new JLabel("Saved successfully!");
        saveStatusLabel.setForeground(Color.GREEN);
        saveStatusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        saveStatusLabel.setVisible(false);
        frame.add(saveStatusLabel, BorderLayout.SOUTH);

        // Add confirmation button
        JButton confirmButton = new JButton("Save and Send Confirmation");
        frame.add(confirmButton, BorderLayout.NORTH);
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveAndSendConfirmation();
            }
        });

        frame.setVisible(true);
    }

    /**
     * Saves data to the database and shows a visual confirmation.
     */
    private void saveAndSendConfirmation() {
        String patientName = patientNameInput.getText();
        String visitDetails = visitDetailsArea.getText();
        String prescription = prescriptionArea.getText();

        // Save to database
        boolean saved = dbManager.saveVisitDetails(patientName, visitDetails, prescription);

        if (saved) {
            // Show green "Saved successfully" message
            saveStatusLabel.setText("Saved and nd confirmation sent!");
            saveStatusLabel.setForeground(Color.GREEN);
            saveStatusLabel.setVisible(true);

            // Clear the input fields
            patientNameInput.setText("");
            visitDetailsArea.setText("");
            prescriptionArea.setText("");
        } else {
            // Show red "Error saving" message
            saveStatusLabel.setText("Error saving details!");
            saveStatusLabel.setForeground(Color.RED);
            saveStatusLabel.setVisible(true);
        }
    }
}