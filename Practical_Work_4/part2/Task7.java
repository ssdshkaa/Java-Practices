package part2;

import java.util.Scanner;

public class Task7 {
    public static String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Пустой ключ");
        }
        return "Данные для " + key;
    }

    public static void printDetails(String key) throws Exception {
        System.out.println(getDetails(key));
    }

    public static void getKey(Scanner scanner) throws Exception {
        System.out.print("Введите ключ: ");
        String key = scanner.nextLine();
        printDetails(key);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            getKey(scanner);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
