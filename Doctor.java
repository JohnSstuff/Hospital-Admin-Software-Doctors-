 /**
 * Represents a doctor within the clinic management system.
 * This class stores key personal and professional details of the doctor.
 *
 * Authors: Princess Chriscent Eshun (pe79)
 */
public class Doctor {
    private int doctorId;
    private int userId;
    private String firstName;
    private String surname;
    private int phoneNumber;
    private String emailAddress;
    private String specialisation;
    private String availability;

    /**
     * Constructs a Doctor object with all relevant attributes.
     *
     * @param doctorId       the unique identifier for the doctor
     * @param userId         the associated user ID from the users table
     * @param firstName      the doctor’s first name
     * @param surname        the doctor’s surname
     * @param phoneNumber    the doctor’s telephone number
     * @param emailAddress   the doctor’s e-mail address
     * @param specialisation the area of medical expertise
     * @param availability   the doctor’s current availability status
     */
    public Doctor(int doctorId, int userId, String firstName, String surname,
                  int phoneNumber, String emailAddress, String specialisation, String availability) {
        this.doctorId = doctorId;
        this.userId = userId;
        this.firstName = firstName;
        this.surname = surname;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.specialisation = specialisation;
        this.availability = availability;
    }

    // Getters (accessor methods)

    public int getDoctorId() {
        return doctorId;
    }

    public int getUserId() {
        return userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getSurname() {
        return surname;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public String getSpecialisation() {
        return specialisation;
    }

    public String getAvailability() {
        return availability;
    }

    /**
     * Provides a readable summary of the doctor.
     *
     * @return a string representation of the doctor
     */
    @Override
    public String toString() {
        return "Dr. " + firstName + " " + surname + " (" + specialisation + ") - Availability: " + availability;
    }
}
