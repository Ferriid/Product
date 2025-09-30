package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Customer {
    private String name;
    private int id;
    public List<Product> myOrder = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public Customer() {
        while (true) {
            System.out.println("Input your name:");
            if (sc.hasNextLine()) {
                this.name = sc.nextLine();
                break;
            } else {
                System.out.println("Please input with letters.");
                sc.next();
            }
        }
        while (true) {
            System.out.println("Input your id:");
            if (sc.hasNextInt()) {
                this.id = sc.nextInt();
                break;
            } else {
                System.out.println("Please input with letters.");
                sc.next();
            }
        }
    }

    public String getName() {
        return name;
    }

    public Customer setName(String name) {
        this.name = name;
        return this;
    }

    public int getId() {
        return id;
    }

    public Customer setId(int id) {
        this.id = id;
        return this;
    }

}