/*
 
 WAP to demonstrate try catch block.

 */


package com.kalpshah;

public class TryCatchDemo {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        
        try {
            // Code that may throw an exception
            System.out.println("Accessing element at index 5: " + numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Handling the exception
            System.out.println("Exception caught: " + e);
        }

        System.out.println("Program continues after the try-catch block.");
    }
}
