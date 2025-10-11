/*
  
W.A.J.P for create Fibonacci Series.

*/


package com.kalpshah;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms :- ");
        int n = sc.nextInt();
        sc.close();

        int first = 0, second = 1;

        System.out.print("Fibonacci Series :- ");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
    }
}
