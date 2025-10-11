/*
 W.A.J.P. Ask the user to enter marks (out of 100)
 Define a method to display grades:
 91-100 AA
 81-90  AB
 71-80  BB
 61-70  BC
 51-60  CD
 41-50  DD
 <=40   Fail
*/

package com.kalpshah;

import java.util.Scanner;

public class MarksGrade {

    // Method to get grade based on marks
    static String getGrade(int marks) {
        return (marks > 100 || marks < 0) ? "Invalid marks entered!" :
               (marks > 90) ? "AA" :
               (marks > 80) ? "AB" :
               (marks > 70) ? "BB" :
               (marks > 60) ? "BC" :
               (marks > 50) ? "CD" :
               (marks > 40) ? "DD" : "Fail";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your marks (out of 100) :- ");
        int marks = sc.nextInt();

        // Call method to get grade
        System.out.println("Grade: " + getGrade(marks));

        sc.close();
    }
}
