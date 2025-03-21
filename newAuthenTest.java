// Astrid Ngodji an589
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

//CREATE DATABASE test_auth_db;
//USE test_auth_db;
//
//CREATE TABLE users (
//    id INT PRIMARY KEY AUTO_INCREMENT,
//    username VARCHAR(50) UNIQUE NOT NULL,
//    password VARCHAR(255) NOT NULL
//);
//
//INSERT INTO users (username, password) VALUES ('testUser', 'testPass');

public class AuthenticationTest {
    private Authentication authentication;  // Ensure correct spelling

    @Before
    public void setUp() throws Exception {
        dbManager = new DBManager();
        authentication = new Authentication(dbManager);  // Use correct class name
    }

    @After
    public void tearDown() throws Exception {
        dbManager.close();
    }

    @Test
    public void testLoginSuccess() {
        // Test with valid credentials
        assertTrue("Valid credentials should return true", 
            authentication.login("testUser", "testPass"));
    }

    @Test
    public void testLoginInvalid() {
        // Test with invalid credentials
        assertFalse("Invalid credentials should return false", 
            authentication.login("wrongUser", "wrongPass"));
    }

    @Test
    public void testLoginInvalidUsername() {
        // Test with invalid username
        assertFalse("Invalid username should return false", 
            authentication.login("wrongUser", "testPass"));
    }

    @Test
    public void testLoginInvalidPassword() {
        // Test with invalid password
        assertFalse("Invalid password should return false", 
            authentication.login("testUser", "wrongPass"));
    }

    @Test
    public void testLoginEmptyUsername() {
        // Test with empty username
        assertFalse("Empty username should return false", 
            authentication.login("", "wrongPass"));
    }

    @Test
    public void testLoginEmptyPassword() {
        // Test with empty password
        assertFalse("Empty password should return false", 
            authentication.login("testUser", ""));
    }

    @Test
    public void testLogout() {
        // Test logout functionality
        String result = authentication.logout();
        assertEquals("User has logged out.", result);
    }
}
