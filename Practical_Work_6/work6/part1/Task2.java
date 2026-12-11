package work6.part1;

import java.util.LinkedList;

public class Task2 {
    public static void main(String[] args) {
        LinkedList<String> countries = new LinkedList<String>();
        countries.add("Германия");
        countries.add("Франция");
        countries.addFirst("Испания");
        countries.addLast("Италия");
        countries.add(1, "Дания");

        System.out.println("Первый элемент: " + countries.getFirst());
        System.out.println("Последний элемент: " + countries.getLast());
        countries.set(1, "Польша");
        System.out.println("Размер списка: " + countries.size());
        System.out.println("Есть Франция: " + countries.contains("Франция"));

        countries.removeFirst();
        countries.removeLast();
        countries.remove("Германия");
        for (String country : countries) {
            System.out.println(country);
        }
    }
}
