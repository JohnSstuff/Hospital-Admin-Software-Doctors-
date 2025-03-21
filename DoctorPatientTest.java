// Astrid Ngodji an589
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;

public class DoctorPatientTest {

    @Before
    public void setUp() throws Exception {
        dbManager = new DBManager();
    }

    @After
    public void tearDown() throws Exception {
        dbManager.close();
    }

    @Test
    public void testGetDoctorPatients() {

        List<String[]> patients = dbManager.getDoctorPatients(1);
        assertNotNull("List should not be null", patients);
        assertFalse("List should have at least one patient", patients.isEmpty());
    }

}