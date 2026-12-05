package work5.part1;

public class Task4 {
    public static void main(String[] args) {
        Student first = new Student(2, "Алексей", 4.6);
        Student second = new Student(5, "Мария", 4.9);

        // Метод compareTo написан в классе Student.
        int result = first.compareTo(second);

        if (result < 0) {
            System.out.println("Первый студент имеет меньший ID");
        } else if (result > 0) {
            System.out.println("Первый студент имеет больший ID");
        } else {
            System.out.println("Номера студентов равны");
        }
    }
}
