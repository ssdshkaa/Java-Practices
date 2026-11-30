package part2;

public class Task6 {
    public static String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("Ключ равен null");
        }
        return "Данные для " + key;
    }

    public static void printMessage(String key) {
        try {
            System.out.println(getDetails(key));
        } catch (NullPointerException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        printMessage("test");
        printMessage(null);
    }
}
