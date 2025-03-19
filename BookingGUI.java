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

public class BookingGUI extends JFrame{

    //Initialise components
    private JFrame frame;
    private JLabel label; //labeling components
    private JTextField textDate;
    private JButton button;
    private DefaultTableModel model;
    private JTable bTable;


    public static void main(String [] args){
        BookingGUI bui = new BookingGUI();
        bui.BGUI();
    }

    public void BGUI(){
        frame = new JFrame("Bookings");
        frame.setSize(800, 600);
        frame.setLayout(new GridBagLayout());

        //adding in a grid(tidies things up)
        GridBagConstraints mainConstraint = new GridBagConstraints();
        mainConstraint.gridx = 0;
        mainConstraint.gridy = 0;

        label = new JLabel("Bookings");
        frame.add(label, mainConstraint);

        //top panel for date input
        mainConstraint.gridx = 1;
        JPanel panel = new JPanel();



        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}


