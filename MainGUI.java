/*
* @author js2377
* Main GUI for the doctor interface
* Good Template for any future GUI's
* This is so we can have a clear layout for different functions for the doctor interface functionality
* This will also house how patients 
*/

import javax.swing.*; // Import swing for GUI components
import javax.swing.JFrame; //import JFrame to create the main window
import javax.swing.JPanel; //import JPanel to create panels to hold other components
import java.awt.*; //Imported the awt toolkit to gain access to gain access to GUI components
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; // import action events and listeners for button clicks
import javax.swing.BorderFactory; // importing border factory in order to border the GUI

public class MainGUI{

    public void GUI(){
    //Creating a new JFrame to hold the app
    JFrame frame = new JFrame();

    //Setting up a panel in the main GUI
    JPanel panel = new JPanel();
    panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
    panel.setLayout(new GridLayout(0, 1));

    //Adding the panel to the frame
    frame.add(panel, BorderLayout.CENTER);
    //Handle a default way of closing the app
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    //Giving the window a title
    frame.setTitle("Doctors Interface");
    frame.pack(); // This is to ensure that any elements in this window are still their preferred size when re-sizing the window
    frame.setVisible(true); // Make the GUI visible
    }

    public static void showGUI(String [] args){
        new MainGUI();
    }

}


