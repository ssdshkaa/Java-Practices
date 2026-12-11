package work5.part1;

public class Task1 {
    public static void insertionSort(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int j = i - 1;

            while (j >= 0 && students[j].compareTo(current) > 0) {
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student(3, "Алексей", 4.2),
            new Student(1, "Мария", 4.8),
            new Student(4, "Иван", 3.9),
            new Student(2, "Ольга", 4.5)
        };

        insertionSort(students);
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
