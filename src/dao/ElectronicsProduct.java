package dao;

import services.Manage;

import java.util.Scanner;

public class ElectronicsProduct extends Product implements Manage<ElectronicsProduct> {
    private int warrantyPeriod;
Scanner sc = new Scanner(System.in);
    public ElectronicsProduct() {
        super();
        while (true){
            System.out.println("Input product period:");
            if (sc.hasNextInt()){
                this.warrantyPeriod=sc.nextInt();
                break;
            }else {
                System.out.println("Input number of period.");
                sc.next();
            }
        }


    }


    @Override
    public void add(ElectronicsProduct electronicsProduct) {
           AllProducts.products.add(electronicsProduct);
    }

    @Override
    public String toString() {
        return "{" +getName()+
                '}';
    }
}
