package dao;

import java.util.Scanner;

public class Product {
    private String name;
    private double price;
    private int id;

    public Product() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Input product name:");
            if (sc.hasNextLine()) {
                this.name = sc.nextLine();
                break;
            } else {
                System.out.println("Please input name with letters.");
                sc.next();
            }
        }
        while (true) {
            System.out.println("Input product price:");
            if (sc.hasNextInt()) {
                this.price = sc.nextInt();
                break;
            } else {
                System.out.println("Please use numbers.");
                sc.next();
            }
        }
        while (true) {
            System.out.println("Input product id:");
            if (sc.hasNextInt()) {
                this.id = sc.nextInt();
                break;
            } else {
                System.out.println("Please use numbers.");
                sc.next();
            }
        }

    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", id=" + id +
                '}';
    }

    public String getName() {
        return name;
    }

    public Product setName(String name) {
        this.name = name;
        return this;
    }

    public double getPrice() {
        return price;
    }

    public Product setPrice(double price) {
        this.price = price;
        return this;
    }

    public int getId() {
        return id;
    }

    public Product setId(int id) {
        this.id = id;
        return this;
    }


}
