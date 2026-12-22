import java.io.*;
import java.nio.file.*;
import java.util.*;

public class SelectionSort {

    public static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        try (BufferedReader br =
                new BufferedReader(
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
            selectionSort(arr);
            long end = System.nanoTime();

            System.out.println("Selection Sort Completed!");
            System.out.println("Records Sorted: " + arr.length);
            System.out.println("Execution Time: "
                    + (end - start) / 1_000_000.0 + " ms");

            Files.createDirectories(Path.of("output"));

            try (PrintWriter writer =
                    new PrintWriter("output/selection_sorted.txt")) {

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