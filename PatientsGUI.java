/*
*   @author js2377
*   PatientGUI
*   Contains show patients functionality
*   Will show all patients in the database in this GUI
*   Will also hold other patient attributes like presrcriptions and prev appointments
*   Also will hold the patient information
*/

//Creating Border components 
import javax.swing.*;  //Used to get JFrame and JPanel
import javax.swing.table.DefaultTableModel;  //To help work with table data
import java.awt.*;  //For access to GUI components(Same as the MainGUI)
import java.util.List;

public class PatientsGUI{

    private DBManager dbManager;

    public PatientsGUI(DBManager dbManager){
        this.dbManager = dbManager;
    }
    public void GUI(){
    //Creating a new JFrame to hold the app
    JFrame frame = new JFrame("Show Patients");
    frame.setSize(600, 400);

    //Setting up a panel in the main GUI
    JPanel panel = new JPanel();
    panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
    panel.setLayout(new GridLayout(0, 1));

    //Adding the panel to the frame
    frame.add(panel, BorderLayout.CENTER);
    //Handle a default way of closing the app
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //Giving the window a title
    frame.pack(); // This is to ensure that any elements in this window are still their preferred size when re-sizing the window
    frame.setVisible(true); // Make the GUI visibl
    //declaring the table headers

    //Declaring the table headers
    String[] headerNames = {"pId", "firstName", "lastName", "gender", "area"};

    //Fetch data from the database manager
    List<String[]> info = dbManager.getPatients();
    String[][] pData = info.toArray(new String[0][]); // convert the list to a String[][]

    //Now creating a table using DefaultTableModel
    DefaultTableModel model = new DefaultTableModel(pData, headerNames);
    JTable table = new JTable(model);
    JScrollPane scrollPane = new JScrollPane(table);


    frame.add(scrollPane, BorderLayout.CENTER);
    frame.setVisible(true); // Setting visibility
    }

    public static void main(String[] args){
        DBManager dbManager = new DBManager();
        PatientsGUI gui = new PatientsGUI(dbManager);
        gui.GUI();
    }

}


