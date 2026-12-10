
package com.tka.library;

import java.util.ArrayList;

public interface LibraryItem {

    void addItem(ArrayList<String> items, String item);

    void searchItem(ArrayList<String> items, String item);

    void removeItem(ArrayList<String> items, String item);
}
