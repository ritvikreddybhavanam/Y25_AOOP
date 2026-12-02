package com.ecommerce.factory;

import com.ecommerce.domain.Product;

public class ClothingFactory implements ProductFactory {

    @Override
    public Product createProduct(int id, String name, double price) {

        return new Product(id, name, "Clothing", price);
    }
}