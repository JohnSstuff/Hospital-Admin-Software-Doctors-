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
        //Arrange: Ctreating a test user
        User testUser = new User ("doctor1", "password", "ROLE_DOCTOR");
        when(userRepository.findByUsername("doctor1")).thenReturn(testUser);

        //Act: Attempt to authorise the user
        boolean authrorisationResult = AuthorisationService.authorise("doctor1", "ROLE_DOCTOR");

        //Assert: verify the result
        assertTrue(authorisationResult, "Doctor should have authorization.");
        verify(userRepository).findByUsername("doctor1")
    }

    @Test
    void testAuthorisedUser_Fail() {
        //Arrange: simulating user not found
        when(userRepository.findByUsername("doctor1")).thenReturn(null);

        //Act: Attempt to authorise a non-existent
        boolean isAuthorise = AuthorisationService.authorise("doctor1",  "ROLE_DOCTOR");

        //Assert: Expect failure in authorisation 
        assertFalse(isAuthorise, "User should not be authorized if not found.")
    }

}