import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CalculatorTest {

    // Instance of Calculator class
    //private final Calculator calculator = new Calculator();
    Calculator c=null;
    CalculatorService service= mock(CalculatorService.class);

    @BeforeAll
    public void setup()
    {
        c=new Calculator(service);
    }

    @Test
    public void testAdd() {
        when(service.add(2,3)).thenReturn(5);
        assertEquals(5, calculator.add(2, 3), "2 + 3 should be 5");
        verify(service.add(2,3));
    }

    @Test
    public void testAdd1() {
        assertNotEquals(8, calculator.add(2, 3), "2 + 3 should be 5");
    }

    @Test
    public void testSubtract() {
        assertEquals(1, calculator.subtract(3, 2), "3 - 2 should be 1");
    }

    @Test
    public void testMultiply() {
        assertEquals(6, calculator.multiply(2, 3), "2 * 3 should be 6");
    }

    @Test
    public void testDivide() {
        assertEquals(2.0, calculator.divide(6, 3), "6 / 3 should be 2.0");
    }

    @Test
    public void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0), "Divide by zero should throw exception");
    }
}