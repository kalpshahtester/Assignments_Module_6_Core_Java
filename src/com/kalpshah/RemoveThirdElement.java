// W.A.J.P to remove the third element from an ArrayList.

package com.kalpshah;

import java.util.ArrayList;

public class RemoveThirdElement {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Mango");
        list.add("Orange");

        System.out.println("Original ArrayList :-\n");
        System.out.println(list);

        // Remove the third element (index 2)
        list.remove(2);

        System.out.println("\nArrayList after removing third element :-\n");
        System.out.println(list);
    }
}
