import java.util.Scanner;

public class Task1 {

    public static String compare(int a, int b) {
        if (a > b) return "a > b";
        if (a < b) return "a < b";
        return "a = b";
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a / b;
    }

    public static boolean isInteger(String input) {
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число (a): ");
        String inputA = scanner.nextLine();

        if (!isInteger(inputA)) {
            System.out.println("Неверный ввод! Введите целое число.");
            return;
        }

        System.out.print("Введите второе число (b): ");
        String inputB = scanner.nextLine();

        if (!isInteger(inputB)) {
            System.out.println("Неверный ввод! Введите целое число.");
            return;
        }

        int a = Integer.parseInt(inputA);
        int b = Integer.parseInt(inputB);

        System.out.println(compare(a, b));

        System.out.println("Сложение: " + add(a, b));
        System.out.println("Вычитание: " + subtract(a, b));
        System.out.println("Умножение: " + multiply(a, b));

        try {
            System.out.println("Деление: " + divide(a, b));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: деление на 0 невозможно");
        }

        scanner.close();
    }
}