import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class Task3Test {

    @Test
    void testEvenNumbersNormal() {
        int[] input = {1,2,3,4,5,6};
        int[] expected = {2,4,6};

        assertArrayEquals(expected, Task3.findEvenNumbers(input));
    }

    @Test
    void testNoEvenNumbers() {
        int[] input = {1,3,5,7};
        int[] expected = {};

        assertArrayEquals(expected, Task3.findEvenNumbers(input));
    }

    @Test
    void testAllEvenNumbers() {
        int[] input = {2,4,6,8};
        int[] expected = {2,4,6,8};

        assertArrayEquals(expected, Task3.findEvenNumbers(input));
    }

    @Test
    void testEmptyArray() {
        int[] input = {};
        int[] expected = {};

        assertArrayEquals(expected, Task3.findEvenNumbers(input));
    }
}