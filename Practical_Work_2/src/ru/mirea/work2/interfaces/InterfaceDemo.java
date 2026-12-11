package ru.mirea.work2.interfaces;

import ru.mirea.pr3.MovablePoint;
import ru.mirea.pr3.MovableCircle;
import ru.mirea.pr3.MovableRectangle;

public class InterfaceDemo {
    public static void main(String[] args) {
        Nameable planet = new Planet("Земля");
        Nameable animal = new Animal("Кот");
        System.out.println(planet.getName());
        System.out.println(animal.getName());

        Printable[] items = {
            new Book("Java"),
            new Magazine("Наука"),
            new Shop("Книги")
        };
        for (Printable item : items) {
            item.print();
        }
        Book.printBooks(items);
        Magazine.printMagazines(items);

        Convertable kelvin = new CelsiusToKelvinConverter();
        Convertable fahrenheit = new CelsiusToFahrenheitConverter();
        System.out.println("0 C = " + kelvin.convert(0) + " K");
        System.out.println("0 C = " + fahrenheit.convert(0) + " F");

        // Классы Movable из первой практической.
        MovablePoint point = new MovablePoint(0, 0, 2, 2);
        point.moveRight();
        System.out.println(point);

        MovableCircle circle = new MovableCircle(0, 0, 1, 1, 5);
        circle.moveUp();
        System.out.println(circle);

        MovableRectangle rectangle = new MovableRectangle(0, 0, 5, 5, 1, 1);
        rectangle.moveDown();
        System.out.println(rectangle);
        System.out.println("Скорости точек совпадают: " + rectangle.SpeedTest());
    }
}
