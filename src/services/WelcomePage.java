package services;

import dao.AllProducts;
import dao.ClothingProduct;
import dao.ElectronicsProduct;

import java.util.Scanner;

public class WelcomePage {


    public final String welocme = "Hi dear customer";
    public static void showMenu (){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please choose operation:\n"+
                "1. Add product to the stock\n"+
                "2. Order product from the stock\n"+
                "3. Search product in the store\n"+
                "4. Show all products\n"+
                "5. Exit");
        int opCode = sc.nextInt();
        sc.nextLine();
        switch (opCode){
            case 1->AddingService.addProductToStock();
            case 2-> Ordering.orderProduct();
            case 3->{
                System.out.println("Input product name you want to search:");
                SearchingProducts.searchProduct(sc.nextLine());
                showMenu();
            }
            case 4->AllProducts.printAllProducts();
            case 5->System.exit(0);

        }
    }
}
