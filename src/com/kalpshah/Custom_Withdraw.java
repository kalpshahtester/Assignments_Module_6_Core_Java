/* W.A.J.P. to create a custom exception if Customer withdraw amount
which is greater than account balance then program will show custom
exception otherwise amount will deduct from account balance.

Account balance is:2000 Enter withdraw
amount:2500

Sorry, insufficient balance, you need more 500 Rs.To perform
this transaction. */




package com.kalpshah;

import java.util.Scanner;

public class Custom_Withdraw {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 2000;

        System.out.println("Account balance :- " + balance);
        System.out.print("Enter withdraw amount :- ");
        int amount = sc.nextInt();

        try {
            if (amount > balance) {
                throw new Exception("Sorry, insufficient balance, you need more " + (amount - balance) + " Rs.");
            }
            balance -= amount;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Final Account Balance :- " + balance + " Rs.");
        sc.close();
    }
}
