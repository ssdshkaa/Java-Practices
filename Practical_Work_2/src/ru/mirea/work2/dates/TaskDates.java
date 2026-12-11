package ru.mirea.work2.dates;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TaskDates {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        format.setLenient(false);

        System.out.print("Когда получено задание (дд.мм.гггг чч:мм): ");
        String input = scanner.nextLine();

        try {
            Date received = format.parse(input);
            Date submitted = new Date();
            System.out.println("Разработчик: Соломатников");
            System.out.println("Получено: " + format.format(received));
            System.out.println("Сдано: " + format.format(submitted));
        } catch (ParseException e) {
            System.out.println("Дата введена неправильно");
        }
    }
}
