/*
  
W.A.J.P to check given number is Armstrong or not ?

*/

package com.kalpshah;

import java.util.Scanner;

public class ArmstrongCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :-  ");
        int num = sc.nextInt();
        sc.close();

        int original = num;
        int result = 0;
        int digits = String.valueOf(num).length(); // count digits

        while (num > 0) {
            int rem = num % 10;
            result += Math.pow(rem, digits);
            num = num / 10;
        }

        if (result == original) {
            System.out.println(original + " is an Armstrong Number.");
        } else {
            System.out.println(original + " is NOT an Armstrong Number.");
        }
    }
}
