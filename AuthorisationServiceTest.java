//gt314
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class AuthorisationServiceTest {
    
    @Mock
    private UserRepository userRepository;//

    @InjectMocks
    private AuthorisationService authorisationService;//

    @BeforeEach
    void setUp() {
        //
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAuthorizeUser_Success() {
        //Arrange
        User testUser = new User ("doctor1", "password", "ROLE_DOCTOR");
        when(userRepository.findByUsername("doctor1")).thenReturn(testUser);

    //Act
        boolean authrorizationResult = AuthorisationService.authorize("doctor1", "ROLE_DOCTOR");

        //Assert
        assertTrue(authorisationResult, "Doctor should have authorization.");
        verify(userRepository).findByUsername("doctor1")
    }

    @Test
    void testAuthorizeUser_Fail() {
        //Arrange
        when(userRepository.findByUsername("doctor1")).thenReturn(null);

        //Act
        boolean isAuthorized = AuthorisationService.authorize("doctor1",  "ROLE_DOCTOR");

        //Assert
        assertFalse(isAuthorized, "User should not be authorized if not found.")
    }

}