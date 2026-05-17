package com.Inventory.service;

import com.Inventory.model.Customer;
import com.Inventory.model.Product;

public class BillingService {

    public void generateBill(Customer customer,
                             int productId,
                             int quantity,
                             InventoryService inventory) {

        Product p = inventory.findProduct(productId);

        if (p != null) {

            if (p.getQuantity() >= quantity) {

                double total =
                        p.getPrice() * quantity;

                p.setQuantity(
                        p.getQuantity() - quantity
                );

                System.out.println(
                        "\n===== BILL ====="
                );

                System.out.println(
                        "Customer Name : "
                        + customer.getCustomerName()
                );

                System.out.println(
                        "Product Name  : "
                        + p.getProductName()
                );

                System.out.println(
                        "Price         : "
                        + p.getPrice()
                );

                System.out.println(
                        "Quantity      : "
                        + quantity
                );

                System.out.println(
                        "Total Amount  : "
                        + total
                );
            }

            else {

                System.out.println(
                        "Insufficient Stock"
                );
            }
        }

        else {

            System.out.println(
                    "Product Not Found"
            );
        }
    }
}