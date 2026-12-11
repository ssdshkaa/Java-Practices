package work6.part2;

import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Task2 {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("data.txt", StandardCharsets.UTF_8)) {
            int symbol;
            while ((symbol = reader.read()) != -1) {
                System.out.print((char) symbol);
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }
}
