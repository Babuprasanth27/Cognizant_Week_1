import org.junit.Test;
import static org.junit.Assert.*;
public class AssertionsTest {
    @Test
    public void testAdditionResult() {
        assertEquals("Sum of 2 and 3 should be 5", 5, 2 + 3);
    }

    @Test
    public void testGreaterThanCondition() {
        assertTrue("5 should be greater than 3", 5 > 3);
    }

    @Test
    public void testLessThanCondition() {
        assertFalse("5 should not be less than 3", 5 < 3);
    }

    @Test
    public void testNullObject() {
        Object obj = null;
        assertNull("Object should be null", obj);
    }

    @Test
    public void testNotNullObject() {
        Object obj = new Object();
        assertNotNull("Object should not be null", obj);
    }
}
