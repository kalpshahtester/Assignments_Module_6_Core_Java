// WAP to find the second largest element in an array

package com.kalpshah;

import java.util.Arrays;

public class Second_Largest_Element {
    public static void main(String[] args) {
        // Example array
        int[] arr = {10, 25, 5, 40, 30};

        // Sort the array in ascending order
        Arrays.sort(arr);

        // The second largest element is at index length-2
        System.out.println("Second Largest Element: " + arr[arr.length - 2]);
    }
}
