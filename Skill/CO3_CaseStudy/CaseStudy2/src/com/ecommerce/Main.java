package com.ecommerce;

import com.ecommerce.domain.*;
import com.ecommerce.factory.*;
import com.ecommerce.builder.*;
import com.ecommerce.payment.*;
import com.ecommerce.discount.*;
import com.ecommerce.delivery.*;
import com.ecommerce.service.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== E-COMMERCE PLATFORM =====");

        ProductFactory electronicsFactory = new ElectronicsFactory();

        ProductFactory clothingFactory = new ClothingFactory();

        Product laptop = electronicsFactory.createProduct(101, "Laptop", 55000);

        Product shirt = clothingFactory.createProduct(102, "Shirt", 1500);

        Order order = new OrderBuilder()
                .setOrderId(501)
                .setCustomerName("Rahul")
                .addProduct(laptop, 1)
                .addProduct(shirt, 2)
                .build();

        PaymentProcessor payment =
                new CreditCardPayment();

        DiscountPolicy discount =
                new PercentageDiscount(10);

        DeliveryService delivery =
                new ExpressDelivery();

        InvoiceGenerator invoice =
                new InvoiceGenerator();

        OrderManager manager =
                new OrderManager(
                        payment,
                        discount,
                        delivery,
                        invoice
                );

        manager.processOrder(order);

        System.out.println(
                "\n===== ABSTRACT FACTORY ====="
        );

        ProductFamilyFactory family =
                new ElectronicsFamilyFactory();

        System.out.println(
                family.createPackaging()
        );

        System.out.println(
                family.createWarranty()
        );

        System.out.println(
                "\n===== SINGLETON ====="
        );

        com.ecommerce.singleton.ConfigurationManager
                config =
                com.ecommerce.singleton
                        .ConfigurationManager.getInstance();

        config.showConfiguration();

        System.out.println(
                "\nApplication completed successfully."
        );
    }
}