package com.campus.shop.app;

import com.campus.shop.model.Date;
import com.campus.shop.model.Product;
import com.campus.shop.model.Shop;
import com.campus.shop.util.PriceUtil;
import com.campus.shop.model.Customer;

import static com.campus.shop.util.PriceUtil.toBaht;
import static com.campus.shop.util.PriceUtil.withVat;

// StoreReport is in the same package: no import.
// String and System are in java.lang: no import.
public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product p2 = new Product("P002", "Pen", 15.0);
        Product p3 = new Product("P003", "Bag", -250.0, 3, "Bags");

        System.out.println("Products created: " + Product.getTotalProducts());
//        System.out.println("Pen with VAT: " + toBaht(withVat(15.0)));
//        System.out.println("Bag 20% off: " + toBaht(PriceUtil.applyDiscount(250.0, 20)));
//        System.out.print("Cheaper: ");
//        Product.cheaper(p1, p2).printInfo();

        System.out.println("Bag price: " + p3.getPrice());
        p3.setPrice(250.0);
        System.out.println("Bag price: " + p3.getPrice());

        System.out.println("Sold 25 notebooks: " + p1.sell(25));
        System.out.println("Sold 5 notebooks: " + p1.sell(5));
        System.out.println("Notebook stock: " + p1.getStock());

        Shop s = new Shop("Campus Store");
        s.addProduct(p1);
        s.addProduct(p2);
        s.addProduct(p3);
        s.printSummary();

        Customer c1 = new Customer("Somchai", 120);
        Customer c2 = new Customer("Suda");
        c2.addPoints(1500);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println("Customers: " + Customer.getTotalCustomers());


//        StoreReport r = new StoreReport("Campus Store", new Date(7, 12, 2026));
//        r.printHeader();
//        r.printFooter();
//        new Product("P003", "Bag", -250.0, 3, "Bags");
//        new Date(7, 12, 2026).toString();
    }
}
