/*
 * @author js2377
 * Show Patients Functionality
 * Shows a table with the patients information in it
 * Grabs information from the database and implements it to 
 */
//Same imports as the previous GUI (MainGUI)
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JButton; // Import swing for GUI components
import javax.swing.JFrame; //import JFrame to create the main window
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class PatientsGUI extends JFrame {

    private JButton button;
    private DBManager dbManager; // Reference to DBManager
    private DefaultTableModel tModel;
    private JScrollPane table;
    private JTable pTable;
    private JLabel pageLabel;

    public static void main(String [] args){
        DBManager dbManager = new DBManager();
        new PatientsGUI(dbManager);
    }

    
    public PatientsGUI(DBManager dbManager){
        this.dbManager = new DBManager();
        showPatients();
    }

    public void showPatients(){
        dbManager = new DBManager();
        pTable = new JTable();

        setTitle("Show Patients");
        setSize(800, 600);
        setLayout(new BorderLayout());


        //adding in a grid to place components for this functionality
        GridBagConstraints mainConstraint = new GridBagConstraints();
        mainConstraint.gridx = 0;
        mainConstraint.gridy = 0;

        String[] headers = {"user id", "date of birth", "medical history"};
        List<String[]> data = dbManager.getPatients();
        String[][] tData = data.toArray(new String[0][]); //convert the list to a String

        //Creating JTable with DefaultTableModel
        tModel = new DefaultTableModel(tData, headers);
        pTable = new JTable(tModel);
        JScrollPane scrollpane = new JScrollPane(pTable);
        
        //Add new label at the top
        pageLabel = new JLabel("Show Patients", SwingConstants.CENTER);
        add(pageLabel, BorderLayout.NORTH);

        //Adding the table to the frame
        add(scrollpane, BorderLayout.CENTER);

        //Back button panel(Takes us back to the main to access other GUI's
        JPanel backPanel = new JPanel();
        button = new JButton("Back");
        backPanel.add(button);
        add(backPanel, BorderLayout.SOUTH);

        // Button action to open MainGUI (go back to it)
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent openNew) {
                new MainGUI().setVisible(true); //works the same as the previous by making the other GUI visible
                dispose(); //Except this time we close the window
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
