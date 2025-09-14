package app;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        // create and fill array with random ints
        int n = 30;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            // random numbers in [0, 99]
            arr[i] = ThreadLocalRandom.current().nextInt(100);
        }

        System.out.println("Original:   " + Arrays.toString(arr));

        // Sort using merge sort
        ArrayUtils.mergeSort(arr);
        System.out.println("Sorted:     " + Arrays.toString(arr));

        // Binary search a value
        int targetExisting = arr[n / 2]; // pick a value from the sorted array
        int idx1 = ArrayUtils.binarySearch(arr, targetExisting);
        System.out.println("Search " + targetExisting + " -> index = " + idx1);

    }
}