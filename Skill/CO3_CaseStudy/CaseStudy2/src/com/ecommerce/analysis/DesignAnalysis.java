package com.ecommerce.analysis;

public class DesignAnalysis {

    public static void main(String[] args) {

        System.out.println("===== E-COMMERCE DESIGN ANALYSIS =====");

        int paymentMethods = 3;
        int deliveryMethods = 4;

        int combinations = paymentMethods * deliveryMethods;

        System.out.println("\nPayment Methods: " + paymentMethods);

        System.out.println("Delivery Methods: " + deliveryMethods);

        System.out.println("Total Combinations: " + combinations);

        System.out.println("\n===== SOLID PRINCIPLES =====");

        System.out.println("SRP: Separate responsibilities");

        System.out.println("OCP: Extend without modifying existing code");

        System.out.println("LSP: Implementations are substitutable");

        System.out.println("ISP: Use smaller specialized interfaces");

        System.out.println("DIP: Depend on abstractions");

        System.out.println("\n===== CREATIONAL PATTERNS =====");

        System.out.println("Factory Method: Product creation");

        System.out.println("Abstract Factory: Product families");

        System.out.println("Builder: Complex order construction");

        System.out.println("\nDesign analysis completed.");
    }
}