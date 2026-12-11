package ru.mirea.work2.dates;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CollectionSpeed {
    public static void checkList(List<Integer> list) {
        long start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list.add(i);
        }
        long addTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            list.add(500, i);
        }
        long insertTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < 100; i++) {
            list.remove(500);
        }
        long removeTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list.contains(i);
        }
        long searchTime = System.nanoTime() - start;

        System.out.println(list.getClass().getSimpleName());
        System.out.println("Добавление: " + addTime + " нс");
        System.out.println("Вставка: " + insertTime + " нс");
        System.out.println("Удаление: " + removeTime + " нс");
        System.out.println("Поиск: " + searchTime + " нс");
    }

    public static void main(String[] args) {
        checkList(new ArrayList<Integer>());
        checkList(new LinkedList<Integer>());
    }
}
