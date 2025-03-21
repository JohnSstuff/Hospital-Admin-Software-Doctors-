//Astrid Ngodji an589
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class AuthorisationTest {

    @Before
    public void setUp() throws Exception {
        dbManager = new DBManager;

        authorisation = new Authorisation(dbManager);
    }

    @After
    public void tearDown() throws Exception {
        dbManager.close();
    }


    @Test
    public void authorised() {
        String role = dbManager.getUserRole("validUser", "validPass");
        assertNotNull("User should be authorized", role);
        assertEquals("admin", role);

    }

    @Test
    public void unauthorised() {
        String role = dbManager.getUserRole("invalidUser", "invalidPass");
        assertNull("User should not be authorized", role);
    }


    @Test
    public void EmptyField() {
        // Test with empty fields (simulate empty user input)
        String role = dbManager.getUserRole("", "");
        assertNull("Empty credentials should not be authorized", role);
    }
}
