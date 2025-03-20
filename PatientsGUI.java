/*
 * @author js2377
 * Show Patients Functionality
 * Shows a table with the patients information in it
 * Grabs information from the database and implements it to 
 */
//Same imports as the previous GUI (MainGUI)
import java.awt.BorderLayout;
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

    private JFrame frame;
    private JButton button;
    private DBManager dbManager; // Reference to DBManager
    private DefaultTableModel tModel;
    private JScrollPane table;
    private JTable pTable;

    public static void main(String [] args){
        PatientsGUI pui = new PatientsGUI();
        pui.PGUI();
    }

    public void PGUI() {

        //Initialise JFrame
        frame = new JFrame();
        dbManager = new DBManager();
        pTable = new JTable();

        frame.setTitle("Show Patients");
        frame.setSize(800, 600);
        setLayout(new BorderLayout());

        //Table Headers
        String[] headers = {"id", "user id", "date of birth", "medical history"};

        List<String[]> data = dbManager.getPatients();
        String[][] tData = data.toArray(new String[0][]); //convert the list to a String

        //Creating JTable with DefaultTableModel
        tModel = new DefaultTableModel(tData, headers);
        pTable = new JTable(tModel);
        JScrollPane scrollpane = new JScrollPane(table);
        
        //Add new label at the top
        JLabel pageLabel = new JLabel("Show Patients", SwingConstants.CENTER);
        add(pageLabel, BorderLayout.NORTH);
        add(scrollpane, BorderLayout.CENTER);

        //Adding the table to the frame
        frame.add(scrollpane, BorderLayout.CENTER);

        //Back button panel(Takes us back to the main to access other GUI's
        JPanel backPanel = new JPanel();
        button = new JButton();
        backPanel.add(button);
        frame.add(backPanel, BorderLayout.SOUTH);

        // Button action to open MainGUI (go back to it)
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent openNew) {
                new MainGUI(dbManager).setVisible(true); //works the same as the previous by making the other GUI visible
                dispose(); //Except this time we close the window
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
