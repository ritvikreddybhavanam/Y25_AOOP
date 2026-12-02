package com.ecommerce.factory;

import com.ecommerce.domain.Product;

public class ClothingFamilyFactory implements ProductFamilyFactory {

    @Override
    public Product createProduct(int id, String name, double price) {

        return new Product(id, name, "Clothing", price);
    }

    @Override
    public String createPackaging() {
        return "Clothing gift packaging";
    }

    @Override
    public String createWarranty() {
        return "30-day clothing replacement";
    }
}