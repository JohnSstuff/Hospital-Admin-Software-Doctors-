/*
 * @author js2377
 * Visit details  GUI
 * My task for this week was viewing the patients visit details and prescriptioons.
 */

 //My task is very similar to show patients, so I imported all of the same tools.
 import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class VisitsGUI extends JFrame{
    //Initialise components
    private JButton button;
    private DBManager dbManager;
    private JTable vpTable; //viewPatients Table
    private JLabel pageLabel;
    private DefaultTableModel tModel;

    public static void main(String [] args){
        DBManager dbManager = new DBManager();
        new VisitsGUI(dbManager);
    }

    public VisitsGUI(DBManager dbManager){
        this.dbManager = new DBManager();
        viewPatients();
    }

    public void viewPatients(){
        dbManager = new DBManager();
        vpTable = new JTable();

        setTitle("Show Patients");
        setSize(800, 600);
        setLayout(new BorderLayout());

        GridBagConstraints mainConstraint = new GridBagConstraints();
        mainConstraint.gridx = 0;
        mainConstraint.gridy = 0;

        //Adding table headers to our table. Identifying the patient ID, full name and prescriptions
        String[] headers = {"patient_id", "first_name", "surname", "prescriptions"};
        List<String[]> data = dbManager.visitPatients();
        String[][] tData = data.toArray(new String[0][]);

        //Creating JTable with DefaultTableModel
        tModel = new DefaultTableModel(tData, headers);
        vpTable = new JTable(tModel);
        JScrollPane scrollpane = new JScrollPane(vpTable);

        pageLabel = new JLabel("Visit Information", SwingConstants.CENTER);
        add(pageLabel, BorderLayout.NORTH);
        add(scrollpane, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
}
