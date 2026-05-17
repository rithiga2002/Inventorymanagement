package com.Inventory.service;

import java.util.ArrayList;

import com.Inventory.model.Product;

public class InventoryService {

    ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {

        products.add(product);

        System.out.println("Product Added Successfully");
    }

    public void viewProducts() {

        System.out.println("\n===== PRODUCT LIST =====");

        for (Product p : products) {

            System.out.println(p);
        }
    }

    public Product findProduct(int id) {

        for (Product p : products) {

            if (p.getProductId() == id) {

                return p;
            }
        }

        return null;
    }
}