package com.tka;


import java.util.ArrayList;

public class Inventory {

    ArrayList<Product> products = new ArrayList<>();

    // Add Product
    public void addProduct(Product p) {
        products.add(p);
        System.out.println("Product Added Successfully!");
    }

    // Display All Products
    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Inventory is Empty!");
            return;
        }

        for (Product p : products) {
            p.displayProduct();
        }
    }

    // Remove Product
    public void removeProduct(int id) {
        boolean found = false;

        for (Product p : products) {
            if (p.productId == id) {
                products.remove(p);
                System.out.println("Product Removed Successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Product Not Found!");
        }
    }

    // Update Product
    public void updateProduct(int id, double newPrice, int newQuantity) {
        for (Product p : products) {
            if (p.productId == id) {
                p.price = newPrice;
                p.quantity = newQuantity;

                System.out.println("Product Updated Successfully!");
                return;
            }
        }

        System.out.println("Product Not Found!");
    }

    // Search Product By Name
    public void searchByName(String name) {
        boolean found = false;

        for (Product p : products) {
            if (p.productName.equalsIgnoreCase(name)) {
                p.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Product Not Found!");
        }
    }

    // Search Product By Category
    public void searchByCategory(String category) {
        boolean found = false;

        for (Product p : products) {
            if (p.category.equalsIgnoreCase(category)) {
                p.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Category Not Found!");
        }
    }

    // Search Product By Price Range
    public void searchByPriceRange(double min, double max) {
        boolean found = false;

        for (Product p : products) {
            if (p.price >= min && p.price <= max) {
                p.displayProduct();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Product Found In This Price Range!");
        }
    }
}
