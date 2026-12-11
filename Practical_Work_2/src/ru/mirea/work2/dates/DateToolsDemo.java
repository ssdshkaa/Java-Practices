package ru.mirea.work2.dates;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Scanner;
import ru.mirea.pr2.Student;

public class DateToolsDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy");
        format.setLenient(false);

        try {
            // Задание 2. Сравнение даты с текущей.
            System.out.print("Введите дату (дд.мм.гггг): ");
            Date enteredDate = format.parse(scanner.nextLine());
            Date today = format.parse(format.format(new Date()));
            if (enteredDate.before(today)) {
                System.out.println("Введённая дата раньше текущей");
            } else if (enteredDate.after(today)) {
                System.out.println("Введённая дата позже текущей");
            } else {
                System.out.println("Даты совпадают");
            }

            // Задание 3. Дата рождения студента.
            System.out.print("Дата рождения студента: ");
            Date birthday = format.parse(scanner.nextLine());
            Student student = new Student("Студент", 5, birthday);
            System.out.println(student);
            student.printBirthDate();

            // Задание 4. Создание Date и Calendar.
            System.out.println("Введите год, месяц, день, часы и минуты:");
            int year = scanner.nextInt();
            int month = scanner.nextInt();
            int day = scanner.nextInt();
            int hour = scanner.nextInt();
            int minute = scanner.nextInt();

            Calendar calendar = new GregorianCalendar(year, month - 1, day, hour, minute);
            calendar.setLenient(false);
            Date date = calendar.getTime();
            System.out.println("Date: " + date);
            System.out.println("Calendar: " + calendar.getTime());
        } catch (ParseException e) {
            System.out.println("Неправильный формат даты");
        } catch (IllegalArgumentException e) {
            System.out.println("Некорректная дата или время");
        }
    }
}
