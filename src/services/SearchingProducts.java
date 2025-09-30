package services;

import dao.AllProducts;
import dao.Product;

import java.util.Optional;

public class SearchingProducts {
    public static boolean searchProduct(String name) {

        var productInStock = AllProducts.products.stream().anyMatch(n -> n.getName().equalsIgnoreCase(name));
        if (productInStock){
            System.out.println("We have this product in our stock.");
            return true;
        }
        else System.out.println("We have not this product in our stock.");
        return false;
    }


}
