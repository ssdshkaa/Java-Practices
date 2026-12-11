package work6.part1;

public class Task3 {
    public static void main(String[] args) {
        MyArrayList countries = new MyArrayList();
        countries.add("Германия");
        countries.add("Франция");
        countries.add("Испания");
        countries.add("Италия");
        countries.add("Польша");
        countries.add("Китай");
        countries.add(1, "Дания");

        countries.set(0, "Россия");
        System.out.println("Второй элемент: " + countries.get(1));
        System.out.println("Есть Китай: " + countries.contains("Китай"));
        countries.remove(2);

        System.out.println("Размер списка: " + countries.size());
        for (int i = 0; i < countries.size(); i++) {
            System.out.println(countries.get(i));
        }
    }
}
