package com.pluralsight.demo.dao;

import com.pluralsight.demo.model.Product;
import java.util.List;

public interface ProductDao {

    void add(Product product);

    List<Product> getAll();
}