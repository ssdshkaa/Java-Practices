package work5.part1;

public class Task2 {
    public static void quickSort(Student[] students, int left, int right,
                                 SortingStudentsByGPA comparator) {
        if (left >= right) {
            return;
        }

        Student pivot = students[right];
        int position = left;

        for (int i = left; i < right; i++) {
            if (comparator.compare(students[i], pivot) <= 0) {
                Student temp = students[i];
                students[i] = students[position];
                students[position] = temp;
                position++;
            }
        }

        students[right] = students[position];
        students[position] = pivot;

        quickSort(students, left, position - 1, comparator);
        quickSort(students, position + 1, right, comparator);
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student(1, "Алексей", 3.5),
            new Student(2, "Мария", 4.9),
            new Student(3, "Иван", 4.1),
            new Student(4, "Ольга", 4.7)
        };

        SortingStudentsByGPA comparator = new SortingStudentsByGPA();
        quickSort(students, 0, students.length - 1, comparator);

        for (Student student : students) {
            System.out.println(student);
        }
    }
}
