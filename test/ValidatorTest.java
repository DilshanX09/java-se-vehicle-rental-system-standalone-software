import com.rideswift.Validator.Validator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class ValidatorTest {
    
    public ValidatorTest(){
    }
    
    @BeforeAll
    public static void setUpClass(){
    
    }
    
    @AfterAll
    public static void tearDownClass(){
    }
    
    @BeforeEach
    public void setUp(){
    }
    
    @AfterEach
    public void tearDown(){
    }

    // Validate username
    
     @Test
    public void testValidUsername() {
        System.out.println("Test valid username...");
        String value = "dilshan@2005";
        boolean expResult = true;
        boolean result = Validator.isUsernameValid(value);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testInValidUsername(){
        System.out.println("Test inValid username...");
        String value = "dils";
        boolean expResult = false;
        boolean result = Validator.isUsernameValid(value);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testEmptyUsername(){
        System.out.println("Test empty username...");
        String value = " ";
        boolean expResult = false;
        boolean result = Validator.isUsernameValid(value);
        assertEquals(expResult, result);
    }
    
    // Validate password 
    
     @Test
    public void testValidPassword() {
        System.out.println("Test valid password...");
        String value = "Dilshan#8824";
        boolean expResult = true;
        boolean result = Validator.isPasswordValid(value);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testInValidPassword(){
        System.out.println("Test inValid password...");
        String value = "dil";
        boolean expResult = false;
        boolean result = Validator.isPasswordValid(value);
        assertEquals(expResult, result);
    }
    
    @Test
    public void testEmptyPassword(){
        System.out.println("Test empty password...");
        String value = " ";
        boolean expResult = false;
        boolean result = Validator.isPasswordValid(value);
        assertEquals(expResult, result);
    }
}
