import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;
import org.junit.jupiter.api.*;

public class GetPatientsTest {

    private PatientsGUI pat;
    private DBManager dbManager;

    @BeforeEach
    void configure() {
        dbManager = new DBManager();
        new MockTable(dbManager); // inserting mock data
        pat = new PatientsGUI(dbManager);
        pat.updateTable(); // Updating the JTable after inserting mock inputs
    }

    @Test
    void testPatientDataMatches() {

        // get patient information from the DBManager
        List<String[]> expectedData = dbManager.getPatients();

        // extract JTable model
        DefaultTableModel model = (DefaultTableModel) pat.pTable.getModel();

        // check row count
        assertEquals(expectedData.size(), model.getRowCount(), "Row count should match the database");

        // check patient IDs to ensure correct data
        Set<String> expPatientsID = new HashSet<>();
        for (String[] row : expectedData) {
            expPatientsID.add(row[0]);
        }

        Set<String> patientsID = new HashSet<>();
        for (int i = 0; i < model.getRowCount(); i++) {
            Object id = model.getValueAt(i, 0); // column 0 is patient_id
            patientsID.add(id.toString());
        }

        assertEquals(expPatientsID, patientsID, "Patient IDs should match database records");
    }
}

// Mock database for inserting patients.
class MockTable {

    private DBManager dbManager;

    public MockTable(DBManager dbManager) {
        this.dbManager = dbManager;
        insertData();
    }

    public void insertData() {
        try {
            dbManager.addPatient(1, "Alice", "Trent", "07123458793", java.sql.Date.valueOf("1990-03-22"), "Peanut allergy");
            dbManager.addPatient(2, "Jester", "Smith", "01227058243", java.sql.Date.valueOf("2000-04-01"), "No allergies");
            dbManager.addPatient(3, "Malachi", "Reedler", "00963142663", java.sql.Date.valueOf("1992-01-03"), "Asthma");
            dbManager.addPatient(4, "Jerry", "Nimblefork", "02345304658", java.sql.Date.valueOf("1988-12-23"), "Asthma");
            dbManager.addPatient(5, "Alice", "Hughes", "01254909234", java.sql.Date.valueOf("2002-07-14"), "Asthma");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}