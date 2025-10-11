/*
  
WAP to calculate the average value of array elements.

*/


package com.kalpshah;

public class AverageArray {
    public static void main(String[] args) {
        // Initialize the array
        int[] numbers = {10, 20, 30, 40, 50};
        
        int sum = 0;  // To store sum of array elements

        // Loop through the array to calculate sum
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Calculate average
        double average = (double) sum / numbers.length;

        // Print the result
        System.out.println("Average of array elements is: " + average);
    }
}
