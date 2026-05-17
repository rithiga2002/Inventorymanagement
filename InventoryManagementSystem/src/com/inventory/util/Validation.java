package com.Inventory.util;

public class Validation {

    public static boolean isValidQuantity(int quantity) {

        if (quantity > 0) {

            return true;
        }

        return false;
    }
}