package services;

import dao.AllProducts;
import dao.Product;

import java.util.List;

public class PriceUp {
    public static void upPriceTo10Percent () {
        AllProducts.products.stream().forEach(n->n.setPrice(n.getPrice()+ n.getPrice()*10/100));
        WelcomePage.showMenu();
    }
}
