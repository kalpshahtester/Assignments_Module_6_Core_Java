/*
 
 W.A.J.P in Java to display the first 10 natural numbers using while loop.
 
 */


package com.kalpshah; 

public class NaturalNumbers {
    public static void main(String[] args) {
        
        int i = 1;   // start with 1 (first natural number)

        System.out.println("The first 10 natural numbers are :- \n");

        // run the loop until i becomes 10
        while (i <= 10) {
            System.out.println(i);  // print the number
            i++;  // increase i by 1
        }
    }
}

