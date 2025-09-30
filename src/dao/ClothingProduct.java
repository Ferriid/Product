package dao;

import services.Manage;

import java.util.Scanner;

public class ClothingProduct extends Product implements Manage<ClothingProduct> {
    private double size;
    Scanner sc = new Scanner(System.in);
    public ClothingProduct() {
        super();
        while (true) {
            System.out.println("Input product size");
            if (sc.hasNextInt()) {
                this.size = sc.nextInt();
                break;
            } else {
                System.out.println("Please input number of size");
                sc.next();
            }
        }
    }


    @Override
    public void add(ClothingProduct addProduct) {
        AllProducts.products.add(addProduct);
    }

    @Override
    public String toString() {
        return "{" +getName()+
                '}';
    }
}
