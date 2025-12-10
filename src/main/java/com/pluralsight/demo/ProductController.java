package com.pluralsight.demo;

import com.pluralsight.demo.dao.ProductDao;
import com.pluralsight.demo.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.List;

 @RestController
 @RequestMapping("products")
public class ProductController {

    private final ProductDao productDao;

    public ProductController(ProductDao productDao) {
        this.productDao = productDao;
    }

    @GetMapping
    public List<Product> getAll() {
        return productDao.getAll();
    }

    @PostMapping
    public void add(@RequestBody Product product) {
        productDao.add(product);
    }
}