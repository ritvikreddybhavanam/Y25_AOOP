package com.ecommerce.prototype;

public class ProductPrototype implements Cloneable {

    private String name;
    private String category;
    private double price;

    public ProductPrototype(String name, String category, double price) {

        this.name = name;
        this.category = category;
        this.price = price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public ProductPrototype clone() {

        return new ProductPrototype(name, category, price);
    }

    public void display() {

        System.out.println(name + " | " + category + " | Rs." + price);
    }
}