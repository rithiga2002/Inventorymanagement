/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Inventory.service;

import java.util.ArrayList;
import java.util.Scanner;

import com.Inventory.model.Product;
import com.Inventory.util.ProductGenerator;

public class InventoryService {

    ArrayList<Product> productList =
            new ArrayList<>();

    public void addProduct(Scanner sc) {

        sc.nextLine();

        System.out.print("Enter Product Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Price : ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity : ");
        int quantity = sc.nextInt();

        String productId =
                ProductGenerator.generateProductId();

        Product product =
                new Product(productId,
                            name,
                            price,
                            quantity);

        productList.add(product);

        System.out.println(
                "\nProduct Added Successfully"
        );

        System.out.println(
                "Product ID : " + productId
        );
    }

    public void viewProducts() {

        System.out.println(
                "\n===== PRODUCT LIST ====="
        );

        for (Product p : productList) {

            System.out.println(
                    p.getProductId()
                    + " | "
                    + p.getProductName()
                    + " | Rs."
                    + p.getPrice()
                    + " | Qty : "
                    + p.getQuantity()
            );

            if (p.getQuantity() < 5) {

                System.out.println(
                        "LOW STOCK ALERT"
                );
            }
        }
    }

    public void updateStock(Scanner sc) {

        System.out.print("Enter Product ID : ");
        String id = sc.next();

        Product product = findProduct(id);

        if (product == null) {

            System.out.println("Product Not Found");
            return;
        }

        System.out.print("Enter New Quantity : ");
        int qty = sc.nextInt();

        product.setQuantity(qty);

        System.out.println(
                "Stock Updated Successfully"
        );
    }

    public Product findProduct(int id) {

        for (Product p : productList) {

            if (p.getProductId().equals(id)) {

                return p;
            }
        }

        return null;
    }

    public ArrayList<Product> getProductList() {

        return productList;
    }
}
