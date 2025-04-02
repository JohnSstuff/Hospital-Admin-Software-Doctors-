//cl686

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class BookingTests {
    private BookingManager bookingManager;
    private Random random;

    @Before
    public void setUp() {
        DBManager dbManager = new DBManager(); // Connects to the db
        bookingManager = new BookingManager(dbManager);
        random = new Random();
    }

    // js2377
    private int getRandomDay() {
        int daysInMonth;

        // For February
        // Number of days fluctuates between 28 & 29 (29 if its a leap year)
        if(month == 2){
            // Number of days fluctuates between 28 & 29 (29 if its a leap year)
            // Creates a LocalDate object representing the 1st day of the given year and month
            daysInMonth = (LocalDate.of(year, month, 1).isLeapYear()) ? 29 : 28;
        }
        // For other months with only 30 days 
        else if(month == 4 || month == 6 || month == 9 || month == 11){
            daysInMonth = 30;
        } 
        else{
            //Rest of the months have 31 days
            daysInMonth = 31;
        }

        //get random day within the valid range
        return random nextInt(daysInMonth) + 1;
        
    }

    private int getRandomMonth() {
        return random.nextInt(12) + 1; // gets a month
    }

    private int getRandomYear() {
        int currentYear = LocalDate.now().getYear();
        return currentYear - 5 + random.nextInt(16); // Can retrieve a random year from -5 or +10
    }

    @Test
    public void testViewBookingsForAnyDate() {

        int day = getRandomDay();
        int month = getRandomMonth();
        int year = getRandomYear();
        String doctorId = "DOC123";

        List<Map<String, Object>> bookings = bookingManager.getBookingsForDoctor(doctorId, month, year);
        assertNotNull("Bookings list should not be null", bookings);
    }

    @Test
    public void testViewBookingsForInvalidMonth() {
        int day = getRandomDay();
        int month = 13; // does a check for any invalid inputs (months)
        int year = getRandomYear();
        String doctorId = "DOC123";

        List<Map<String, Object>> bookings = bookingManager.getBookingsForDoctor(doctorId, month, year);
        assertNotNull("Bookings list should not be null", bookings);
        assertTrue("Bookings list should be empty for invalid month", bookings.isEmpty());
    }

    @Test
    public void testViewBookingsForNonExistentDoctor() {
        int day = getRandomDay();
        int month = getRandomMonth();
        int year = getRandomYear();
        String doctorId = "INVALID_DOC";

        List<Map<String, Object>> bookings = bookingManager.getBookingsForDoctor(doctorId, month, year);
        assertNotNull("Bookings list should not be null", bookings);
        assertTrue("Bookings list should be empty for a non-existent doctor", bookings.isEmpty());
    }
}
