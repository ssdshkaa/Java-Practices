package ru.mirea.work2.shop;

import java.util.ArrayList;
import ru.mirea.pr4.Computer;

public class Shop {
    private ArrayList<Computer> computers = new ArrayList<Computer>();

    public void addComputer(Computer computer) {
        computers.add(computer);
    }

    public boolean removeComputer(int index) {
        if (index < 0 || index >= computers.size()) {
            return false;
        }
        computers.remove(index);
        return true;
    }

    public boolean removeComputer(Computer computer) {
        return computers.remove(computer);
    }

    public Computer findComputer(String text) {
        for (Computer computer : computers) {
            if (computer.toString().toLowerCase().contains(text.toLowerCase())) {
                return computer;
            }
        }
        return null;
    }

    public Computer getComputer(int index) {
        return computers.get(index);
    }

    public int getComputerCount() {
        return computers.size();
    }
}
