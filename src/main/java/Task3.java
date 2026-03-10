import java.util.Arrays;

public class Task3 {

    public static int[] findEvenNumbers(int[] array) {
        return Arrays.stream(array)
                .filter(num -> num % 2 == 0)
                .toArray();
    }

    public static void main(String[] args) {
        int[] array = {1,2,3,4,5,6,7,8,9,10};

        int[] evens = findEvenNumbers(array);

        System.out.print("Чётные числа: ");
        for (int num : evens) {
            System.out.print(num + " ");
        }
    }
}