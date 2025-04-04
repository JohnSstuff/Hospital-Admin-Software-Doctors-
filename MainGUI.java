/*
* @author js2377
* Main GUI for the doctor interface
* Good Template for any future GUI's
* This is so we can have a clear layout for different functions for the doctor interface functionality
* This will also house how patients 
*/

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton; // Import swing for GUI components
import javax.swing.JFrame; //import JFrame to create the main window
import javax.swing.JLabel;
import javax.swing.JTextField; //import JPanel to create panels to hold other components

public class MainGUI extends JFrame{

    //Initialise components
    private JFrame frame;
    private JLabel label; //labeling components
    private JTextField textField;
    private JButton button;

    public void GUI(){
        frame = new JFrame("MainGUI");
        frame.setSize(800, 600);
        frame.setLayout(new GridBagLayout());

        //adding in a grid(tidies things up)
        GridBagConstraints mainConstraint = new GridBagConstraints();
        mainConstraint.gridx = 0;
        mainConstraint.gridy = 0;

        label = new JLabel("Welcome to the Main hub!");
        frame.add(label, mainConstraint);

        DBManager dbManager = new DBManager();
        mainConstraint.gridy = 1;
        button = new JButton("Show Patients");
        frame.add(button, mainConstraint);

        //Now we make the button actually work.
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent openPat){
                DBManager dbManager = new DBManager();
                new PatientsGUI(dbManager).setVisible(true); //Opens the other JFrame after button click
            }
        });

        mainConstraint.gridy=2;
        button = new JButton("Search Bookings");
        frame.add(button, mainConstraint);
        
        //Adding the new button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent openBook){
                DBManager dbManager = new DBManager();
                new BookingGUI(dbManager).setVisible(true);
            }
        });

        mainConstraint.gridy = 3;
        button = new JButton("Visit Details");
        frame.add(button, mainConstraint);

        //Adding the new button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent openBook) {
                new VisitsGUI(dbManager).setVisible(true);
            }
        });

        mainConstraint.gridy = 4;
        button = new JButton("Send Message Interface");
        frame.add(button, mainConstraint);

        //Adding the new button
        String username;
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent openBook) {
                new DoctorSendInterface(dbManager, username).setVisible(true);
            }
        });

        mainConstraint.gridy = 5;
        button = new JButton("DoctorGUI");
        frame.add(button, mainConstraint);

        //Adding the new button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent openBook) {
                new DoctorGUI(dbManager).setVisible(true);
            }
        });

        mainConstraint.gridy = 6;
        button = new JButton("Doctor send message");
        frame.add(button, mainConstraint);

        //Adding the new button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent openBook) {
                new DoctorSendInterface(dbManager, username).setVisible(true);
            }
        });

        mainConstraint.gridy = 6;
        button = new JButton("Bookings");
        frame.add(button, mainConstraint);

        //Adding the new button
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent openBook) {
                new BookingGUI(dbManager).setVisible(true);
            }
        });
        
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public static void main(String [] args){
        MainGUI ui = new MainGUI();
        ui.GUI();
    }
}


