package com.tka;

public class Main {

	public static void main(String[] args) {

		Inventory inventory = new Inventory();

		inventory.addProduct(new Product(101, "Laptop", "Electronics", 55000, 10));

		inventory.addProduct(new Product(102, "Mobile", "Electronics", 20000, 15));

		inventory.addProduct(new Product(103, "Shoes", "Fashion", 2500, 20));

		inventory.addProduct(new Product(104, "Watch", "Accessories", 1500, 12));

		System.out.println("\n===== ALL PRODUCTS =====");
		inventory.displayProducts();

		System.out.println("\n===== SEARCH BY NAME =====");
		inventory.searchByName("Laptop");

		System.out.println("\n===== SEARCH BY CATEGORY =====");
		inventory.searchByCategory("Electronics");

		System.out.println("\n===== SEARCH BY PRICE RANGE =====");
		inventory.searchByPriceRange(1000, 3000);

		System.out.println("\n===== UPDATE PRODUCT =====");
		inventory.updateProduct(101, 60000, 8);

		System.out.println("\n===== REMOVE PRODUCT =====");
		inventory.removeProduct(103);

		System.out.println("\n===== FINAL INVENTORY =====");
		inventory.displayProducts();
	}
}
