/*
 
 WAP to find the maximum and minimum value of an array.
 
 */



package com.kalpshah;

public class MaxMinArray {
    public static void main(String[] args) {
        // Initialize the array
        int[] numbers = {12, 45, 7, 89, 34, 23};

        // Initialize max and min with the first element of the array
        int max = numbers[0];
        int min = numbers[0];

        // Loop through the array to find max and min
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        // Print the results
        System.out.println("Maximum value in the array: " + max);
        System.out.println("Minimum value in the array: " + min);
    }
}
