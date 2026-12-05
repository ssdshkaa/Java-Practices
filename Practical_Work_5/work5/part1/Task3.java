package work5.part1;

public class Task3 {
    public static void mergeSort(Student[] students, int left, int right) {
        if (left >= right) {
            return;
        }

        int middle = (left + right) / 2;
        mergeSort(students, left, middle);
        mergeSort(students, middle + 1, right);
        merge(students, left, middle, right);
    }

    public static void merge(Student[] students, int left, int middle, int right) {
        Student[] result = new Student[right - left + 1];
        int i = left;
        int j = middle + 1;
        int k = 0;

        while (i <= middle && j <= right) {
            if (students[i].compareTo(students[j]) <= 0) {
                result[k++] = students[i++];
            } else {
                result[k++] = students[j++];
            }
        }

        while (i <= middle) {
            result[k++] = students[i++];
        }
        while (j <= right) {
            result[k++] = students[j++];
        }

        for (int index = 0; index < result.length; index++) {
            students[left + index] = result[index];
        }
    }

    public static void main(String[] args) {
        Student[] first = {
            new Student(4, "Алексей", 4.0),
            new Student(1, "Мария", 4.8)
        };
        Student[] second = {
            new Student(3, "Иван", 3.9),
            new Student(2, "Ольга", 4.5)
        };

        Student[] all = new Student[first.length + second.length];
        for (int i = 0; i < first.length; i++) {
            all[i] = first[i];
        }
        for (int i = 0; i < second.length; i++) {
            all[first.length + i] = second[i];
        }

        mergeSort(all, 0, all.length - 1);
        for (Student student : all) {
            System.out.println(student);
        }
    }
}
