package work5.part1;

import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student first, Student second) {
        if (first.getGpa() > second.getGpa()) {
            return -1;
        }
        if (first.getGpa() < second.getGpa()) {
            return 1;
        }
        return 0;
    }
}
