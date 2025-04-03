import java.sql.Connection;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
// author gt314
public class VisitDetailsTest {
    private  VisitDetails visitDetails;
    private Connection conn;

    @Before
    public void setUp() {
        DBManager dbManager = new DBManager();
        conn = dbManager.getConnection();
        visitDetails = new VisitDetails(conn);
    }

    @Test
    public void testAddVisit() {
        boolean success = visitDetails.addVisit(10, 1, 101, "2025-04-04 10:30:00", "Patients has flue symptoms", "Paracetamol 500mg");
        assertTrue("Visit should be added successfully", success);
    }

    @Test
    public void testRetrieveVisits() {
        List<String[]> visits = visitDetails.getVisitsForPatient(1);
        assertNotNull("Visit list should not be null", visits);
        assertFalse("Visit list should not be empty", visits.isEmpty());
    }


}
