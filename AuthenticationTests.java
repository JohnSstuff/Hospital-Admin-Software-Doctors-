//an589
import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

public class AuthenticationTests {
    authentication auth;
    // Authentication
    @Before
    public void initAuth() {
        // authentication class
        auth = new authentication();
    }

    @Test
    public void testSuccessfulLogin() {
        // Test a valid login -
        String username = "Bob123";
        String password = "password123";
        String result = auth.login(username, password);
        assertEquals("welcome, " +username + "!", result);
    }

    @Test
    public void testInvalidPassword() throws Exception {
        // Test with an Invalid password
        String username = "Bob123";
        String password = "password123";
        if (!password.equals("password123")){
            String result = auth.login(username, "wrongpassword");
            assertEquals("invalid credentials", result);
            throw new Exception("invalid credentials - Enter the correct password");
        }

    }

    @Test
    public void testInvalidUsername() throws Exception {
        // Test with a Invalid username
        String username = "Bob123";
        String password = "password123";
        if (!username.equals("Bob123")){
            String result = auth.login("Bo123", password);
            assertEquals("invalid credentials", result);
            throw new Exception("invalid credentials - Enter the correct username");
        }

    }

    @Test
    public void testInvalidLogin() throws Exception {
        // Test with an Invalid login
        String username = "Bob123";
        String password = "password123";
        if (!username.equals("Bob123") && !password.equals("password123")){
            String result = auth.login("Bo123", "wrongpassword");
            assertEquals("invalid credentials", result);
            throw new Exception("invalid credentials - Enter the correct details");
        }

    }

    @Test
    public void testEmptyFields() throws Exception {
        // Test with an empty username and password
        String result = auth.login("", "");
        assertEquals("invalid credentials", result);
    }
}
