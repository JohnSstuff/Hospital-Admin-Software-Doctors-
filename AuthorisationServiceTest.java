//gt314
import static org.junit.jupiter.api.Assrtions.*;
import static org.Mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class AuthorisationServiceTest {
    
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthorisationService AuthorisationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAuthorizeUser_Success() {
        User testUser = new User ("doctor1", "password", "ROLE_DOCTOR");
        when(userRepository.findByUsername("doctor1")).thenReturn(testUser);

        boolean authrorizationResult = AuthorisationService.authorize("doctor1", "ROLE_DOCTOR");

        assertTrue(authrorizationResult, "Doctor should have authorization.");
    }

    @Test
    void testAuthorizeUser_Fail() {
        when(userRepository.findByUsername("doctor1")).thenReturn(null);

        boolean isAuthorized = AuthorisationService.authorize("doctor1",  "ROLE_DOCTOR");

        assertFalse(isAuthorized, "User should not be authorized if not found.")
    }

}