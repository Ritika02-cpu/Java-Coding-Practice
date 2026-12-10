
package com.tka.library;

import java.util.ArrayList;

public class DVD implements LibraryItem {

    @Override
    public void addItem(ArrayList<String> items, String item) {
        items.add(item);
        System.out.println(item + " DVD added successfully");
    }

    @Override
    public void searchItem(ArrayList<String> items, String item) {

        boolean found = false;

        for (String s : items) {
            if (s.equalsIgnoreCase(item)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(item + " DVD found");
        } else {
            System.out.println(item + " DVD not found");
        }
    }

    @Override
    public void removeItem(ArrayList<String> items, String item) {

        if (items.remove(item)) {
            System.out.println(item + " DVD removed successfully");
        } else {
            System.out.println(item + " DVD not found");
        }
    }
}
