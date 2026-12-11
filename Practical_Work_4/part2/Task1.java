package part2;

public class Task1 {
    public static void exceptionDemo() {
        int a = 2;
        int b = 0;
        try {
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль");
        }
        System.out.println("Дробное деление: " + (2.0 / 0.0));
    }

    public static void main(String[] args) {
        exceptionDemo();
    }
}
