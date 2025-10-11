/*
  
WAP to concatenate a given string to the end of another string.


*/


package com.kalpshah;

public class ConcatenateStrings {
    public static void main(String[] args) {
        // Initialize two strings
        String str1 = "Hello, ";
        String str2 = "World!";

        // Method 1: Using + operator
        String result1 = str1 + str2;
        System.out.println("Concatenated string using + operator: " + result1);

        // Method 2: Using concat() method
        String result2 = str1.concat(str2);
        System.out.println("Concatenated string using concat() method: " + result2);
    }
}
