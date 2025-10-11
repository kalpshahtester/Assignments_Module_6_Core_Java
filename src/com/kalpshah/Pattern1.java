/*
 
 W.A.J.P to Print pattern Given Below.
 
 */



package com.kalpshah;

public class Pattern1 {
    public 
    static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
