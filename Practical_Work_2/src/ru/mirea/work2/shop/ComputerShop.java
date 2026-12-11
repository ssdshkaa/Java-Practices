package ru.mirea.work2.shop;

import java.util.Scanner;
import ru.mirea.pr4.Computer;

public class ComputerShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Shop shop = new Shop();
        ComputerInput input = new ScannerComputerInput(scanner);

        while (true) {
            System.out.println("1 - Добавить, 2 - Удалить, 3 - Найти, 4 - Список, 0 - Выход");
            String choice = scanner.nextLine();

            if (choice.equals("0")) {
                break;
            }

            if (choice.equals("1")) {
                try {
                    Computer computer = input.readComputer();
                    shop.addComputer(computer);
                    System.out.println("Компьютер добавлен");
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка ввода: " + e.getMessage());
                }
            } else if (choice.equals("2")) {
                showAll(shop);
                System.out.print("Номер компьютера: ");
                try {
                    int number = Integer.parseInt(scanner.nextLine());
                    if (shop.removeComputer(number)) {
                        System.out.println("Компьютер удалён");
                    } else {
                        System.out.println("Такого номера нет");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Нужно ввести число");
                }
            } else if (choice.equals("3")) {
                System.out.print("Введите текст для поиска: ");
                Computer found = shop.findComputer(scanner.nextLine());
                if (found == null) {
                    System.out.println("Компьютер не найден");
                } else {
                    System.out.println(found);
                }
            } else if (choice.equals("4")) {
                showAll(shop);
            } else {
                System.out.println("Нет такого пункта");
            }
        }
    }

    public static void showAll(Shop shop) {
        if (shop.getComputerCount() == 0) {
            System.out.println("Список пуст");
        }
        for (int i = 0; i < shop.getComputerCount(); i++) {
            System.out.println(i + ": " + shop.getComputer(i));
        }
    }
}
