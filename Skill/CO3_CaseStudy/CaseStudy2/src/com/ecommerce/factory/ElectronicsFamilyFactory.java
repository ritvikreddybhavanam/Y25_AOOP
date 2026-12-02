package com.ecommerce.factory;

import com.ecommerce.domain.Product;

public class ElectronicsFamilyFactory implements ProductFamilyFactory {

    @Override
    public Product createProduct(int id, String name, double price) {

        return new Product(id, name, "Electronics", price);
    }

    @Override
    public String createPackaging() {
        return "Protective electronics packaging";
    }

    @Override
    public String createWarranty() {
        return "1-year electronics warranty";
    }
}