import java.io.*;
import java.nio.file.*;
import java.util.*;

public class QuickSort {

    public static void quickSort(int[] arr, int low, int high) {

        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] <= pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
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

            for (int i = 0; i < arr.length; i++) {
                arr[i] = numbers.get(i);
            }

            long start = System.nanoTime();

            quickSort(arr, 0, arr.length - 1);

            long end = System.nanoTime();

            System.out.println("Quick Sort Completed!");
            System.out.println("Records Sorted: " + arr.length);
            System.out.println("Execution Time: "
                    + (end - start) / 1_000_000.0 + " ms");

            Files.createDirectories(Path.of("output"));

            try (PrintWriter writer =
                    new PrintWriter("output/quick_sorted.txt")) {

                for (int value : arr) {
                    writer.println(value);
                }
            }

            System.out.println("Sorted data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}