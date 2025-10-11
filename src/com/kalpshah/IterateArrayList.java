// W.A.J.P to iterate through all elements in an ArrayList.

package com.kalpshah;

import java.util.ArrayList;

public class IterateArrayList {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Mango");
        list.add("Orange");

        System.out.println("Elements of ArrayList :- \n");
        for (String fruit : list) {
            System.out.println(fruit);
        }
    }
}
