import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class Task1Test {

    @Test
    void testCompareGreater() {
        assertEquals("a > b", Task1.compare(10, 5));
    }

    @Test
    void testCompareLess() {
        assertEquals("a < b", Task1.compare(3, 8));
    }

    @Test
    void testCompareEqual() {
        assertEquals("a = b", Task1.compare(4, 4));
    }

    @Test
    void testAddition() {
        assertEquals(7, Task1.add(3, 4));
    }

    @Test
    void testValidNumber() {
        assertTrue(Task1.isInteger("123"));
    }

    @Test
    void testInvalidNumber() {
        assertFalse(Task1.isInteger("abc"));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Task1.divide(5, 0);
        });
    }
}