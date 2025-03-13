//cl686 booking test 

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

public class BookingTests {
    private BookingManager bookingManager;
    private Random random;

    @Before
    public void setUp() {
        DBManager dbManager = new DBManager(); //connects to the db
        bookingManager = new BookingManager(dbManager);
        random = new Random();
    }

    private int getRandomMonth() {
        return random.nextInt(12) + 1; // gets a random month
    }

    private int getRandomYear() {
        int currentYear = LocalDate.now().getYear();
        return currentYear - 5 + random.nextInt(16); // can retrieve a random year from -5 or +10
    }

    @Test
    public void testViewBookingsForAnyDate() {
        int month = getRandomMonth();
        int year = getRandomYear();
        String doctorId = "DOC123";

        List<Booking> bookings = bookingManager.getBookingsForDoctor(doctorId, month, year);
        assertNotNull("Bookings list should not be null", bookings);
    }

    @Test
    public void testViewBookingsForInvalidMonth() {
        int month = 13; // checks for invalid months
        int year = getRandomYear();
        String doctorId = "DOC123";

        List<Booking> bookings = bookingManager.getBookingsForDoctor(doctorId, month, year);
        assertNotNull("Bookings list should not be null", bookings);
        assertTrue("Bookings list should be empty for invalid month", bookings.isEmpty());
    }

    @Test
    public void testViewBookingsForNonExistentDoctor() {
        int month = getRandomMonth();
        int year = getRandomYear();
        String doctorId = "INVALID_DOC";

        List<Booking> bookings = bookingManager.getBookingsForDoctor(doctorId, month, year);
        assertNotNull("Bookings list should not be null", bookings);
        assertTrue("Bookings list should be empty for a non-existent doctor", bookings.isEmpty());
    }
}
