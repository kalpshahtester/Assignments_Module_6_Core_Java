/*
 
 WAP to compute the sum of the first 100 prime numbers.
 
 */



package com.kalpshah;

public class SumOfPrimes {
    public static void main(String[] args) {
        int count = 0;  // To count how many primes we have found
        int num = 2;    // Starting number to check for prime
        int sum = 0;    // To store the sum of primes

        while (count < 100) {  // Loop until we find 100 primes
            if (isPrime(num)) {
                sum += num;   // Add prime number to sum
                count++;      // Increment prime count
            }
            num++;  // Check next number
        }

        System.out.println("Sum of first 100 prime numbers is: " + sum);
    }

    // Method to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
