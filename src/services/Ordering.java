package services;

import dao.AllProducts;
import dao.Customer;
import dao.Product;

import java.util.Optional;
import java.util.Scanner;

public class Ordering {
    public static void orderProduct() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Sign in..");
        Customer customer = new Customer();
        System.out.println("Input name of product you want:");
        String productName = sc.nextLine();
        if (SearchingProducts.searchProduct(productName)) {
            System.out.println("Press 1 to add to chart\n" +
                    "Press 2 to searching another product\n" +
                    "Press 0 for exit");
            int chooseProduct = sc.nextInt();
            switch (chooseProduct) {
                case (1) -> NewCustomers.addOrder(productName, customer);
                case (2) -> orderProduct();
                case (0) -> System.exit(0);
            }
            System.out.println("Press 1 if you want to continue\n" +
                    "Press 0 for exit");
            int chooseNextStep = sc.nextInt();
            if (chooseNextStep==0) System.exit(0);
            else WelcomePage.showMenu();

        } else {
            System.out.println("Press 1 to searching another product\n" +
                    "Press 0 for exit");
            int chooseNextStep = sc.nextInt();
            if (chooseNextStep==0) System.exit(0);
            else orderProduct();
        }


    }
}
