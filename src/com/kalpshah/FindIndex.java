/*
  
WAP to find the index of an array element.

*/


package com.kalpshah;

public class FindIndex {
    public static void main(String[] args) {
        // Initialize the array
        int[] numbers = {5, 10, 15, 20, 25};
        
        int target = 15;  // Element to find
        int index = -1;   // Variable to store index (-1 means not found)

        // Loop through the array
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                index = i;
                break;  // Exit the loop once element is found
            }
        }

        // Print the result
        if (index != -1) {
            System.out.println("Element " + target + " found at index: " + index);
        } else {
            System.out.println("Element " + target + " not found in the array.");
        }
    }
}
