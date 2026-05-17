package com.Inventory.admin;

import java.util.Scanner;

import com.Inventory.service.AdminService;
import com.inventorey.service.AdminService;

public class AdminLogin {

    public void login() {

        Scanner sc = new Scanner(System.in);

        AdminService adminService = new AdminService();

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        boolean result =
                adminService.login(username, password);

        if (result) {

            System.out.println("Login Successful");
        }

        else {

            System.out.println("Invalid Username or Password");
        }
    }
}