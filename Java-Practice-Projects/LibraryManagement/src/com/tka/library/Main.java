
package com.tka.library;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {

		ArrayList<String> books = new ArrayList<>();
		ArrayList<String> dvds = new ArrayList<>();

		Book b = new Book();
		DVD d = new DVD();

		b.addItem(books, "Java Programming");
		b.addItem(books, "Python Programming");

		b.searchItem(books, "Java Programming");

		b.removeItem(books, "Python Programming");

		System.out.println("----------------------");

		d.addItem(dvds, "Avengers");
		d.addItem(dvds, "Iron Man");

		d.searchItem(dvds, "Avengers");

		d.removeItem(dvds, "Iron Man");

		System.out.println("----------------------");

		System.out.println("Available Books: " + books);
		System.out.println("Available DVDs: " + dvds);
	}
}
