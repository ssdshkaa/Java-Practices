package ru.mirea.work2.api;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Random;

public class DateRandomCalendarDemo {
    public static void main(String[] args) {
        // Задание 3. Date.
        Date date = new Date();
        long[] times = {10000, 100000, 1000000, 10000000,
                100000000, 1000000000, 10000000000L, 100000000000L};
        for (long time : times) {
            date.setTime(time);
            System.out.println(date.toString());
        }

        // Задание 4. Random.
        Random random = new Random(1000);
        for (int i = 0; i < 50; i++) {
            System.out.print(random.nextInt(100) + " ");
        }
        System.out.println();

        // Задание 5. GregorianCalendar.
        GregorianCalendar calendar = new GregorianCalendar();
        printDate(calendar);
        calendar.setTimeInMillis(1234567898765L);
        printDate(calendar);
    }

    public static void printDate(GregorianCalendar calendar) {
        int year = calendar.get(GregorianCalendar.YEAR);
        int month = calendar.get(GregorianCalendar.MONTH) + 1;
        int day = calendar.get(GregorianCalendar.DAY_OF_MONTH);
        System.out.println(year + "-" + month + "-" + day);
    }
}
