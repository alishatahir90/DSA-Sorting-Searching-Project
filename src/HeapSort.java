
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class HeapSort {

    static void heapify(int arr[], int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest])
            largest = left;

        if (right < n && arr[right] > arr[largest])
            largest = right;

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    static void heapSort(int arr[]) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(
                new FileReader("Dataset/retail_combined.csv")
            );

            br.readLine();

            int arr[] = new int[1000];
            int count = 0;
            String line;

            while ((line = br.readLine()) != null && count < 1000) {
                String[] data = line.split(
                    ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1
                );

                try {
                    arr[count] = Integer.parseInt(data[3].trim());
                    count++;
                } catch (Exception e) {
                    // Skip invalid quantity
                }
            }

            br.close();

            arr = Arrays.copyOf(arr, count);

            long start = System.nanoTime();
            heapSort(arr);
            long end = System.nanoTime();

            Files.createDirectories(Path.of("output"));

            PrintWriter writer = new PrintWriter(
                "output/heap_sorted.txt"
            );

            for (int value : arr)
                writer.println(value);

            writer.close();

            System.out.println("Heap Sort Completed!");
            System.out.println("Records: " + count);
            System.out.println("Execution Time: "
                + (end - start) / 1_000_000.0 + " ms");
            System.out.println("Sorted data saved!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}