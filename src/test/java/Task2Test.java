import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class Task2Test {

    @Test
    void testIdenticalStrings() {
        String result = Task2.compareStrings("hello", "hello");
        assertEquals("Строки идентичны", result);
    }

    @Test
    void testDifferentStrings() {
        String result = Task2.compareStrings("hello", "world");
        assertEquals("Строки неидентичны", result);
    }

    @Test
    void testCaseSensitive() {
        String result = Task2.compareStrings("Hello", "hello");
        assertEquals("Строки неидентичны", result);
    }

    @Test
    void testEmptyStrings() {
        String result = Task2.compareStrings("", "");
        assertEquals("Строки идентичны", result);
    }
}