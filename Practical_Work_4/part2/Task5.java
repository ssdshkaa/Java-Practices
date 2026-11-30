package part2;

public class Task5 {
    public static void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("Ключ равен null");
            }
            System.out.println("Ключ: " + key);
        } catch (NullPointerException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        getDetails(null);
        getDetails("test");
    }
}
