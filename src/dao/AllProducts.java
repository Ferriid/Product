package dao;

import services.WelcomePage;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class AllProducts {
   public static List<Product> products = new ArrayList<>();

  public static void printAllProducts() {
     System.out.println(products);
     WelcomePage.showMenu();
  }

}
