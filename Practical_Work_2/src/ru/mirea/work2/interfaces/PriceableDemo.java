package ru.mirea.work2.interfaces;

class PricedBook implements Priceable {
    private double price;

    public PricedBook(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}

class Phone implements Priceable {
    private double price;

    public Phone(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}

public class PriceableDemo {
    public static void main(String[] args) {
        Priceable[] items = {new PricedBook(500), new Phone(15000)};
        for (Priceable item : items) {
            System.out.println("Цена: " + item.getPrice());
        }
    }
}
