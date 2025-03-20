// Princess Chriscent Eshun pe79

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import javax.swing.*;
import java.util.List;

public class DoctorMessageTest {
    private DBManager dbManager;
    private JTextArea messageSpace;
    private JTextArea recipientMessage;
    private JTextArea logArea;

    @BeforeEach
    void setUp() {
        // Connects to the test database
        dbManager = new DBManager();

        // Initializes the JTextArea/ GUI components
        messageSpace = new JTextArea();
        recipientMessage = new JTextArea();
        logArea = new JTextArea();
    }

    // Test: Successfully Sending a Message to an Admin
    @Test
    void testSendMessageToAdmin_Success() {
        recipientMessage.setText("admin_user");  // Simulate selecting an admin
        messageSpace.setText("Test message from doctor to admin");  // Simulate message input

        int senderId = 1;  // Example doctor ID
        int receiverId = dbManager.getUserIdByUsername(recipientMessage.getText()); // Retrieve recipient ID

        boolean sent = sendMessageToAdmin(senderId, receiverId, messageSpace.getText());
        assertTrue(sent, "Message should be successfully sent to the admin.");
    }

    // Test: Sending an Empty Message Should Fail
    @Test
    void testSendMessageToAdmin_EmptyMessage() {
        recipientMessage.setText("admin_user");
        messageSpace.setText(""); // Empty message

        int senderId = 1;
        int receiverId = dbManager.getUserIdByUsername(recipientMessage.getText());

        boolean sent = sendMessageToAdmin(senderId, receiverId, messageSpace.getText());
        assertFalse(sent, "Empty messages should not be sent.");
    }

    // Test: Sending a Message to a Nonexistent Admin Should Fail
    @Test
    void testSendMessageToInvalidAdmin() {
        recipientMessage.setText("non_existent_admin");
        messageSpace.setText("Hello, are you there?");

        int senderId = 1;
        int receiverId = dbManager.getUserIdByUsername(recipientMessage.getText());

        boolean sent = sendMessageToAdmin(senderId, receiverId, messageSpace.getText());
        assertFalse(sent, "Message should fail when recipient is invalid.");
    }

    // Test: Admin Successfully Retrieving Messages
    @Test
    void testAdminRetrieveMessages_Success() {
        int adminId = 2; // Example admin ID
        List<String> messages = dbManager.getMessagesForAdmin(adminId);

        assertNotNull(messages, "Messages retrieved should not be null.");
        assertFalse(messages.isEmpty(), "Admin should have messages in their inbox.");
    }

    // Test: Admin Retrieving Messages When There Are None
    @Test
    void testAdminRetrieveMessages_EmptyInbox() {
        int adminId = 99; // Assume this admin ID has no messages
        List<String> messages = dbManager.getMessagesForAdmin(adminId);

        assertNotNull(messages, "Message list should not be null.");
        assertEquals(1, messages.size(), "Admin should see a 'No messages found' message.");
        assertEquals("No messages found.", messages.get(0), "The retrieved message should indicate an empty inbox.");
    }

    // Test: Sending and Retrieving a Message (Full Flow)
    @Test
    void testSendAndRetrieveMessageFlow() {
        recipientMessage.setText("admin_user");
        messageSpace.setText("Urgent: Need assistance.");

        int senderId = 1;
        int receiverId = dbManager.getUserIdByUsername(recipientMessage.getText());

        boolean sent = sendMessageToAdmin(senderId, receiverId, messageSpace.getText());
        assertTrue(sent, "Message should be successfully sent.");

        List<String> messages = dbManager.getMessagesForAdmin(receiverId);
        assertNotNull(messages, "Messages should be retrieved.");
        assertFalse(messages.isEmpty(), "Admin should have received a new message.");
        assertTrue(messages.get(0).contains("Urgent: Need assistance."), "Retrieved message should match the sent message.");
    }

    // Method to Send a Message to Admin (Simulating GUI)
    private boolean sendMessageToAdmin(int senderID, int recipientID, String message) {
        if (recipientID == -1 || message.trim().isEmpty()) {
            return false; // Fail if recipient is invalid or message is empty
        }
        try {
            dbManager.addMessage(senderID, recipientID, message);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
