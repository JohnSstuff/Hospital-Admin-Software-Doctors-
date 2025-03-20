/*
 * @author js2377
 * Main GUI for the doctor interface
 * Good Template for any future GUI's
 * This is so we can have a clear layout for different functions for the doctor interface functionality
 * This will also house how patients
 */
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel; // Import swing for GUI components
import javax.swing.JPanel; //import JFrame to create the main window
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
//cl686 imports for the month and year part of code
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;
import javax.swing.*;



public class BookingGUI extends JFrame {


    //Initialise components
    private JFrame frame;
    private JLabel label; // labeling components
    private JTextField textDate;
    private JButton button;
    private DefaultTableModel model;
    private JTable bTable;


    public static void main(String[] args) {
        DBManager dbManager = new DBManager();
        new BookingGUI(dbManager);
    }
    public void BGUI() {
        frame = new JFrame("Bookings");
        frame.setSize(800, 600);
        frame.setLayout(new GridBagLayout());


        GridBagConstraints mainConstraint = new GridBagConstraints();
        mainConstraint.gridx = 0;
        mainConstraint.gridy = 0;

        label = new JLabel("Bookings");
        frame.add(label, mainConstraint);


        mainConstraint.gridx = 1;
        JPanel panel = new JPanel();

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // cl686 added the features so that the doctor is able to select bookings by month and year
    private DBManager dbManager;
    private JComboBox<String> monthDropdown;
    private JComboBox<Integer> yearDropdown;
    private JButton searchButton;
    private JTable bookingsTable;
    private DefaultTableModel tableModel;

    public BookingGUI(DBManager dbManager) {
        this.dbManager = dbManager;
        initializeGUI();
    }

    private void initializeGUI() {
        setTitle("Doctor's Bookings");
        setSize(800, 600);
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(5, 5, 5, 5);

        // title
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        add(new JLabel("View Bookings by Month & Year"), constraints);

        // drop down menu for the month selection
        constraints.gridy = 1;
        constraints.gridwidth = 1;
        add(new JLabel("Select Month:"), constraints);
        constraints.gridx = 1;
        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        monthDropdown = new JComboBox<>(months);
        add(monthDropdown, constraints);

        // drop down menu for the year selection
        constraints.gridx = 0;
        constraints.gridy = 2;
        add(new JLabel("Select Year:"), constraints);
        constraints.gridx = 1;
        yearDropdown = new JComboBox<>();
        for (int i = 2020; i <= 2030; i++) {  // lets u check the years 2020 to 2030
            yearDropdown.addItem(i);
        }
        add(yearDropdown, constraints);

        // search button
        constraints.gridx = 0;
        constraints.gridy = 3;
        constraints.gridwidth = 2;
        searchButton = new JButton("Search Bookings");
        add(searchButton, constraints);

        // table that displays the bookings
        constraints.gridx = 0;
        constraints.gridy = 4;
        constraints.gridwidth = 2;
        tableModel = new DefaultTableModel(new String[]{"ID", "Doctor ID", "Patient ID", "Date", "Status"}, 0);
        bookingsTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(bookingsTable);
        scrollPane.setPreferredSize(new Dimension(700, 300));
        add(scrollPane, constraints);

        // Button Click Listener
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchBookings();
            }
        });

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private void searchBookings() {
        int month = monthDropdown.getSelectedIndex() + 1;
        int year = (int) yearDropdown.getSelectedItem();
        String doctorId = JOptionPane.showInputDialog(this, "Enter Doctor ID:");

        if (doctorId == null || doctorId.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid Doctor ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int doctorIdInt = Integer.parseInt(doctorId.trim());  // Convert String to int
        List<Map<String, Object>> bookings = dbManager.getDoctorBookings(doctorIdInt, month, year);

        // clears table from previous check
        tableModel.setRowCount(0);

        // shows the reasults of the search
        for (Map<String, Object> booking : bookings) {
            tableModel.addRow(new Object[]{
                    booking.get("id"),
                    booking.get("doctor_id"),
                    booking.get("patient_id"),
                    booking.get("appointment_date"),
                    booking.get("status")
            });
        }

        if (bookings.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No bookings found for the selected month and year.", "No Results", JOptionPane.INFORMATION_MESSAGE);
        }
    }


}
