import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

/**
 * Unit tests for DoctorService Class
 * uses Mockito to mock the repository and validate the business Logic
 */

class DoctorServiceTest {
    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private DoctorService doctorService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCommitDoctor_Success() {
        //Arrange
        Doctor doctor = new Doctor(1L, "Dr. Smith", "Cardiology");
        when(doctorRepository.save(doctor)).thenReturn(doctor);

        //Act
        Doctor result = doctorService.commitDoctor(doctor);

        //Assert
        assertNotNull(result, "Doctor should be committed successfully.");
        assertEquals(doctor.getId(), result.getId(), "Doctor ID should match.");
        verify(doctorRepository).save(doctor);
    }

    @Test
    void testCommitDoctor_Failure() {
        //Arrange
        Doctor doctor = new Doctor(2L, "Dr. Dan", "Neurology");
        when(doctorRepository.save(doctor)).thenThrow(new RuntimeException("Database error"));

        //Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> doctorService.commitDoctor(doctor));

        assertEquals("Database error", exception.getMessage(), "Exception message should match expected error");
        verify(doctorRepository).save(doctor);
    }
}