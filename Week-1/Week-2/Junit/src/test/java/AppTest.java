import org.example.Calculator;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AppTest {
    @Test
    public void testAddition() {
        Calculator calculator = new Calculator();
        int result1 = calculator.add(2, 3);

    }
    @Test
    public void testSubtract(){
        Calculator calculator = new Calculator();
        int result2 = calculator.subtract(10,5);

        assertEquals(5,result2);
    }
}
