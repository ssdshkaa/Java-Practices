package ru.mirea.work2.shop;

import java.util.Scanner;
import ru.mirea.pr4.Brand;
import ru.mirea.pr4.Computer;
import ru.mirea.pr4.Memory;
import ru.mirea.pr4.Monitor;
import ru.mirea.pr4.Processor;

public class ScannerComputerInput implements ComputerInput {
    private Scanner scanner;

    public ScannerComputerInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public Computer readComputer() {
        System.out.println("Марки: ASUS, ACER, LENOVO, HP");
        System.out.print("Марка: ");
        Brand brand = Brand.valueOf(scanner.nextLine().trim().toUpperCase());

        System.out.print("Модель процессора: ");
        String model = scanner.nextLine();

        System.out.print("Частота (МГц): ");
        int frequency = Integer.parseInt(scanner.nextLine());

        System.out.print("Память (ГБ): ");
        int memory = Integer.parseInt(scanner.nextLine());

        System.out.print("Диагональ монитора: ");
        double diagonal = Double.parseDouble(scanner.nextLine());

        if (frequency <= 0 || memory <= 0 || diagonal <= 0) {
            throw new IllegalArgumentException("Частота, память и диагональ должны быть больше нуля");
        }

        return new Computer(brand, new Processor(model, frequency),
                new Memory(memory), new Monitor(diagonal));
    }
}
