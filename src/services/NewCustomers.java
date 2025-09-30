package services;

import dao.AllProducts;
import dao.Customer;
import dao.Product;

import java.util.Scanner;

public class NewCustomers extends Customer{
    Scanner sc = new Scanner(System.in);
    public void newCustomer() {
        Customer customer = new Customer();
        System.out.println("Please enter your name:");
        customer.setName(sc.nextLine());
        System.out.println("Enter your id:");
        customer.setId(sc.nextInt());
    }

    public static void addOrder (String name, Customer customer) {
        var product = AllProducts.products.stream()
            .filter(p -> p.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
        customer.myOrder.add(product);
        System.out.println("Product was successfully added to your chart.");
    }
}
