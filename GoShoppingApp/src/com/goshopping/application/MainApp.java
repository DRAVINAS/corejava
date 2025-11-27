package com.goshopping.application;

import com.goshopping.framework.*;

public class MainApp {
    public static void main(String[] args) {
        ShopFactory factory = new GSShopFactory();

        PrimeAcc prime = factory.getNewPrimeAcc(101, "Dravina", 5000.0f, true);
        NormalAcc normal = factory.getNewNormalAcc(102, "Ravi", 3000.0f, 150.0f);

        prime.bookProduct(1200.0f);
        System.out.println(prime.toString());

        normal.bookProduct(800.0f);
        System.out.println(normal.toString());
    }
}