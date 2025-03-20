//Princess Chriscent Eshun pe79

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import  javax.swing.*;

public class DoctorMessageTest {
    private DBManager dbManager;
    private JTextArea MessageSpace;
    private JTextArea recipientMessage;
    private JTextArea logArea;

    @BeforeEach

    void setUp() {
        //Ensures connects to the test database
        dbManager = new DBManager();

        //Initialises the JTextArea/ GUI components
        MessageSpace = new JTextArea();
        recipientMessage = new JTextArea();
        logArea = new JTextArea();
    }

    @Test
    void testSendMessagetoAdmin() {
        //Test sending a message
        recipientMessage.setText("add message admin");
        //Set the message to be sent
        MessageSpace.setText("message sent to admin");
        //Send message to admin
        boolean sent = sendMessagetoAdmin(1,2, MessageSpace.getText());
        assertTrue(sent, "Message has been successfully sent to admin");

    }

    //Method to send message to admin
    private boolean sendMessagetoAdmin(int senderID, int recipientID, String message) {
        try {
            //Add message to the database
            dbManager.addMessage(senderID, recipientID, message);
            return true;
        } catch (Exception e) { //Catches any exceptions
            return false;
        }
    }

}
