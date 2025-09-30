package services;

import dao.AllProducts;
import dao.ClothingProduct;
import dao.ElectronicsProduct;

import java.util.Scanner;

public class AddingService {
    public static void addProductToStock() {
        Scanner sc = new Scanner(System.in);
        int prType = 0;
        while (true) {
            System.out.println("Choose product type:\n" +
                    "1. Electronic product\n" +
                    "2. Clothing product");
            if (sc.hasNextInt()) {
                prType = sc.nextInt();
                break;
            } else {
                System.out.println("Please try again.");
                sc.next();
            }
        }

        switch (prType) {
            case 1 -> AllProducts.products.add(new ElectronicsProduct());
            case 2 -> AllProducts.products.add(new ClothingProduct());
        }
        System.out.println("Product succesfully added.");
        int chooseNextStep =0;
        while (true) {
            System.out.println("Choose next step:\n" +
                    "1. Add new product\n" +
                    "2. Main menu\n" +
                    "3. Exit");
            if (sc.hasNextInt()) {
                chooseNextStep = sc.nextInt();
            } else {
                System.out.println("Try again:");
                sc.next();
                continue;
            }
            switch (chooseNextStep) {
                case 1 -> addProductToStock();
                case 2 -> WelcomePage.showMenu();
                case 3 -> System.exit(0);
                default -> System.out.println("Choose one of three steps");
            }
        }
    }
}
