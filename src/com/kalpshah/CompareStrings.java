/*
  
WAP to Compare Two String.

*/



package com.kalpshah;

public class CompareStrings {
    public static void main(String[] args) {
        // Initialize two strings
        String str1 = "Hello";
        String str2 = "World";

        // 1. Compare using equals() method (checks exact content)
        if (str1.equals(str2)) {
            System.out.println("The strings are equal.");
        } else {
            System.out.println("The strings are not equal.");
        }

        // 2. Compare using compareTo() method (lexicographical comparison)
        int result = str1.compareTo(str2);
        if (result == 0) {
            System.out.println("The strings are lexicographically equal.");
        } else if (result < 0) {
            System.out.println("String 1 comes before String 2 lexicographically.");
        } else {
            System.out.println("String 1 comes after String 2 lexicographically.");
        }
    }
}
