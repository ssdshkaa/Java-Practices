package work5.part1;

public class Student implements Comparable<Student> {
    private int idNumber;
    private String name;
    private double gpa;

    public Student(int idNumber, String name, double gpa) {
        this.idNumber = idNumber;
        this.name = name;
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public int compareTo(Student other) {
        if (idNumber < other.idNumber) {
            return -1;
        }
        if (idNumber > other.idNumber) {
            return 1;
        }
        return 0;
    }

    @Override
    public String toString() {
        return "ID: " + idNumber + ", " + name + ", GPA: " + gpa;
    }
}
