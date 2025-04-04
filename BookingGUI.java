/*
 * @author js2377 & cl686
 * BookingGUI for the Doctors interface
 * Handles bookings by date, month and year
 * This will house the patients assigned to the relevant doctor
 */
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;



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
    //js2377 added selection by date so the doctor could select the date the booking falls on
    private DBManager dbManager;
    private JComboBox<String> monthDropdown;
    private JComboBox<Integer> yearDropdown;
    private JComboBox<Integer> dateDropdown;
    private JButton searchButton;
    private JTable bookingsTable;
    private DefaultTableModel tableModel;
    //edited to enable authorisation checks pe79 on gui
    public BookingGUI(DBManager dbManager, String username) {
        this.dbManager = dbManager;

        AuthorisationManager auth = new AuthorisationManager(dbManager);

        if (!auth.isAuthorised(username, "doctor")) {
            JOptionPane.showMessageDialog(null,
                    "Access denied. Only doctors may view this interface.",
                    "Authorisation Error",
                    JOptionPane.ERROR_MESSAGE);
            dispose(); // Close window if not authorised
            return;
        }

        initializeGUI(); // continue setting up GUI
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
        add(new JLabel("View Bookings by Date, Month & Year"), constraints);

        //Drop down menu for selecting the date
        constraints.gridx = 0;
        constraints.gridy = 1;
        constraints.gridwidth = 1;
        add(new JLabel("Select Date:"), constraints);
        constraints.gridx = 1;
        constraints.gridy = 1;
        dateDropdown = new JComboBox<>();
        add(dateDropdown, constraints);

        // drop down menu for the month selection
        constraints.gridx = 0;
        constraints.gridy = 2;
        constraints.gridwidth = 1;
        add(new JLabel("Select Month: "), constraints);
        constraints.gridx = 1;
        constraints.gridy = 2;
        String[] months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        monthDropdown = new JComboBox<>(months);
        add(monthDropdown, constraints);

        // drop down menu for the year selection
        constraints.gridx = 0;
        constraints.gridy = 3;
        add(new JLabel("Select Year:"), constraints);
        constraints.gridx = 1;
        constraints.gridy = 3;
        yearDropdown = new JComboBox<>();
        for (int i = 2020; i <= 2030; i++) {  // lets u check the years 2020 to 2030
            yearDropdown.addItem(i);
        }
        add(yearDropdown, constraints);

        // search button
        constraints.gridx = 0;
        constraints.gridy = 4;
        constraints.gridwidth = 2;
        searchButton = new JButton("Search Bookings");
        add(searchButton, constraints);

        // table that displays the bookings
        constraints.gridx = 0;
        constraints.gridy = 5;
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

        //populate the date dropdown as the month and year selected changes
        monthDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                populateDate();
            }
        });

         yearDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                populateDate();
            }
        });

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private void populateDate(){
        dateDropdown.removeAllItems(); 
        int selMonth = monthDropdown.getSelectedIndex() + 1;
        int selYear = (int) yearDropdown.getSelectedItem();
        //getting days in selected month and year (important ESPECIALLY for february as the dates in that month are shorter and change on leap years)
        int daysInMonth = java.time.YearMonth.of(selYear, selMonth).lengthOfMonth();
        //increment days in month by selected month & year

        for(int day = 1; day <= daysInMonth; day++){
            dateDropdown.addItem(day);
        }
    }

    private void searchBookings() {
        int month = monthDropdown.getSelectedIndex() + 1;
        int year = (int) yearDropdown.getSelectedItem();
        int date = java.time.YearMonth.of(year, month).lengthOfMonth();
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
