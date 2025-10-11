// WAP to reverse an array of integer values

package com.kalpshah;

import java.util.Arrays;

public class Reverse_Array {
    public static void main(String[] args) {
    	
        // Original array
    	
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Original Array: " + Arrays.toString(arr));

        // Reverse the array 
        
        int n = arr.length;
        for (int i = 0; i < n / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[n - 1 - i];
            arr[n - 1 - i] = temp;
        }

        // Display reversed array
        
        System.out.println("Reversed Array: " + Arrays.toString(arr));
    }
}
