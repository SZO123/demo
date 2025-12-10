package com.pluralsight.demo.dao;

import com.pluralsight.demo.model.Product;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

// @Component
public class SimpleProductDao implements ProductDao {

    private final List<Product> products = new ArrayList<>();

    public SimpleProductDao() {
        products.add(new Product(1, "Keyboard", "Electronics", 49.99));
        products.add(new Product(2, "Mouse", "Electronics", 24.99));
        products.add(new Product(3, "Office Chair", "Furniture", 149.99));
    }

    @Override
    public void add(Product product) {
        products.add(product);
    }

    @Override
    public List<Product> getAll() {
        return new ArrayList<>(products);
    }
}