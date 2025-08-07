import org.example.Calculator;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class CalculatorTest {
    @Before
    public void setUp() {
        System.out.println("Setting up Calculator");
        Calculator calculator = new Calculator();
    }
    @After
    public void tearDown() {
        System.out.println("Cleaning up Calculator");
        Calculator calculator = null;
    }
    @Test
    public void testAddition() {
        Calculator calculator = new Calculator();
        int a = 10;
        int b = 20;
        int result = calculator.add(a, b);
        assertEquals("10 + 20 should be 30", 30, result);
    }
    @Test
    public void testSubtraction() {
        Calculator calculator = new Calculator();
        int a = 50;
        int b = 20;
        int result = calculator.subtract(a, b);
        assertEquals("50 - 20 should be 30", 30, result);
    }
    @Test
    public void testMultiply() {
        Calculator calculator = new Calculator();
        int a = 50;
        int b = 20;
        int result = calculator.multiply(a, b);
        assertEquals("50 * 20 should be 1000", 100, result);
    }
}
