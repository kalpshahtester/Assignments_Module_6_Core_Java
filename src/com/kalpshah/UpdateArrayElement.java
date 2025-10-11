// W.A.J.P to update specific array element by given element.

package com.kalpshah;

import java.util.ArrayList;

public class UpdateArrayElement {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Mango");
        list.add("Orange");

        System.out.println("\n Original ArrayList :-");
        System.out.println(list);

        // Update specific element
        list.set(2, "Grapes"); // replacing "Cherry" with "Grapes"

        System.out.println("\n Updated ArrayList :-");
        System.out.println(list);
    }
}
