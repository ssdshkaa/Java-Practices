package work6.part2;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите текст для добавления: ");
        String text = scanner.nextLine();

        try (FileWriter writer = new FileWriter("data.txt", StandardCharsets.UTF_8, true)) {
            writer.write(text);
            writer.write(System.lineSeparator());
            System.out.println("Текст добавлен в файл");
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }
}
