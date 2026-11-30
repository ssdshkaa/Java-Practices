package part2;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String input = scanner.next();
        try {
            int number = Integer.parseInt(input);
            System.out.println(2 / number);
        } catch (Exception e) {
            // Общий Exception перехватывает оба вида ошибок.
            System.out.println("Ошибка: " + e.getClass().getSimpleName());
        }
    }
}
