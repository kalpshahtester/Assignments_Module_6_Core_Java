/*
 
 WAP to sum values of an array.
 
 */



package com.kalpshah;

public class SumArray {
    public static void main(String[] args) {
        // Initialize the array
        int[] numbers = {5, 10, 15, 20, 25};
        
        int sum = 0;  // Variable to store sum

        // Loop through the array
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];  // Add each element to sum
        }

        // Print the result
        System.out.println("Sum of array elements is: " + sum);
    }
}
