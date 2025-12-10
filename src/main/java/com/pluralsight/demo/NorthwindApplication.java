package com.pluralsight.demo;


import com.pluralsight.demo.dao.ProductDao;
import com.pluralsight.demo.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class NorthwindApplication implements CommandLineRunner {

    @Autowired
    private ProductDao productDao;

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("Product Admin Menu");
            System.out.println("1. List Products");
            System.out.println("2. Add Product");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    listProducts();
                    break;
                case "2":
                    addProduct(scanner);
                    break;
                case "3":
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    private void listProducts() {
        List<Product> products = productDao.getAll();
        System.out.println();
        System.out.println("Current Products:");
        for (Product product : products) {
            System.out.println(product);
        }
    }

    private void addProduct(Scanner scanner) {
        System.out.println();
        System.out.println("Add New Product");

        System.out.print("Product Id: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Category: ");
        String category = scanner.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        Product product = new Product(id, name, category, price);
        productDao.add(product);

        System.out.println("Product added.");
    }
}