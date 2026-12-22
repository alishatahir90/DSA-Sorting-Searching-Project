import java.io.*;
import java.util.*;

public class BinarySearch {

    static int binarySearch(int arr[], int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target)
                return mid;

            if (arr[mid] < target)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {2, 5, 8, 12, 16, 23, 38, 45, 56, 72};

        int target = 23;

        long start = System.nanoTime();
        int result = binarySearch(arr, target);
        long end = System.nanoTime();

        if (result != -1)
            System.out.println("Element found at index: " + result);
        else
            System.out.println("Element not found!");

        System.out.println("Execution Time: "
            + (end - start) / 1_000_000.0 + " ms");
    }
}