package com.ecommerce.factory;

import com.ecommerce.domain.Product;

public interface ProductFamilyFactory {

    Product createProduct(int id, String name, double price);

    String createPackaging();

    String createWarranty();
}
