package com.ecommerce.factory;

import com.ecommerce.domain.Product;

public interface ProductFactory {
    Product createProduct(int id, String name, double price);
}
