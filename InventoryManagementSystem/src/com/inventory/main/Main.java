package com.Inventory.main;

import java.util.Scanner;

import com.Inventory.model.Customer;
import com.Inventory.model.Product;
import com.Inventory.service.BillingService;
import com.Inventory.service.InventoryService;
import com.Inventory.service.ReportService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        InventoryService inventory = new InventoryService();
        BillingService billing = new BillingService();
        ReportService report = new ReportService();

        while (true) {

            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Generate Bill");
            System.out.println("4. View Sales Report");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    Product p =
                            new Product(id, name, price, quantity);

                    inventory.addProduct(p);

                    break;

                case 2:

                    inventory.viewProducts();

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String cname = sc.nextLine();

                    Customer c = new Customer(cname);

                    System.out.print("Enter Product ID: ");
                    int pid = sc.nextInt();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    billing.generateBill(
                            c,
                            pid,
                            qty,
                            inventory
                    );

                    break;

                case 4:

                    report.showReport();

                    break;

                case 5:

                    System.out.println("Thank You...");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}