
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class MergeSort {

    public static void mergeSort(int[] arr, int left, int right) {

        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];

        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j])
                arr[k++] = L[i++];
            else
                arr[k++] = R[j++];
        }

        while (i < n1)
            arr[k++] = L[i++];

        while (j < n2)
            arr[k++] = R[j++];
    }

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("Dataset/retail_combined.csv"))) {

            String line = br.readLine();

            while ((line = br.readLine()) != null
                    && numbers.size() < 1000) {

                String[] data = line.split(
                    ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                if (data.length > 3) {
                    try {
                        numbers.add(Integer.parseInt(data[3].trim()));
                    } catch (NumberFormatException e) {
                        // Skip invalid values
                    }
                }
            }

            int[] arr = new int[numbers.size()];

            for (int i = 0; i < arr.length; i++)
                arr[i] = numbers.get(i);

            long start = System.nanoTime();

            mergeSort(arr, 0, arr.length - 1);

            long end = System.nanoTime();

            System.out.println("Merge Sort Completed!");
            System.out.println("Records Sorted: " + arr.length);
            System.out.println("Execution Time: "
                    + (end - start) / 1_000_000.0 + " ms");

            Files.createDirectories(Path.of("output"));

            try (PrintWriter writer =
                    new PrintWriter("output/merge_sorted.txt")) {

                for (int value : arr)
                    writer.println(value);
            }

            System.out.println("Sorted data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}