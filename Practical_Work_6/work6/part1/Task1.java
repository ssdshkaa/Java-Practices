package work6.part1;

import java.util.ArrayList;

public class Task1 {
    public static void main(String[] args) {
        ArrayList<String> countries = new ArrayList<String>();
        countries.add("Германия");
        countries.add("Франция");
        countries.add("Испания");
        countries.add(1, "Италия");

        System.out.println("Второй элемент: " + countries.get(1));
        countries.set(1, "Дания");
        System.out.println("Размер списка: " + countries.size());
        System.out.println("Есть Франция: " + countries.contains("Франция"));

        countries.remove("Германия");
        countries.remove(0);
        for (String country : countries) {
            System.out.println(country);
        }

        Object[] array = countries.toArray();
        System.out.println("Размер массива: " + array.length);
    }
}
