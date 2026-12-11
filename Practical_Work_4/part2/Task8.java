package part2;

import java.util.Scanner;

public class Task8 {
    public static String getDetails(String key) throws Exception {
        if (key.trim().isEmpty()) {
            throw new Exception("Пустой ключ");
        }
        return "Данные для " + key;
    }

    public static void printDetails(String key) throws Exception {
        System.out.println(getDetails(key));
    }

    public static void getKey(Scanner scanner) {
        while (true) {
            System.out.print("Введите ключ: ");
            if (!scanner.hasNextLine()) {
                return;
            }
            String key = scanner.nextLine();
            try {
                printDetails(key);
                return;
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                System.out.println("Попробуйте ещё раз");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        getKey(scanner);
    }
}
