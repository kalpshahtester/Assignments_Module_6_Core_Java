/*

WAP to demonstrate multiple catch blocks.

 */



package com.kalpshah;

public class MultipleCatchDemo {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;

            // This will cause ArithmeticException
            int result = a / b;

            // This line will not execute because exception occurs above
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]); // ArrayIndexOutOfBoundsException

        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide a number by zero.");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of range.");
        } 
        catch (Exception e) {
            System.out.println("General Exception: " + e.getMessage());
        }

        System.out.println("Program continues after handling exceptions...");
    }
}
