// WAP to Copy one array into another

package com.kalpshah;

public class CopyArrayClone {
    public static void main(String[] args) {
        // Original array
        int[] originalArray = {1, 2, 3, 4, 5};

        // Copying array using clone()
        int[] copiedArray = originalArray.clone();

        // Display original array
        System.out.print("Original Array :- \n");
        for (int num : originalArray) {
            System.out.print(num + " ");
        }

        // Display copied array
        System.out.print("\nCopied Array :- \n");
        for (int num : copiedArray) {
            System.out.print(num + " ");
        }
    }
}
