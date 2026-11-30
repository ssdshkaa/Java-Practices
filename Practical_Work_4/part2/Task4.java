package part2;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        try {
            int number = Integer.parseInt(scanner.next());
            System.out.println(2 / number);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно целое число");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль");
        } finally {
            System.out.println("Блок finally выполнен");
        }
    }
}
