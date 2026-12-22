
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class InsertionSort {

    public static void insertionSort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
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

            insertionSort(arr);

            long end = System.nanoTime();

            System.out.println("Insertion Sort Completed!");
            System.out.println("Records Sorted: " + arr.length);
            System.out.println("Execution Time: "
                    + (end - start) / 1_000_000.0 + " ms");

            Files.createDirectories(Path.of("output"));

            try (PrintWriter writer =
                    new PrintWriter("output/insertion_sorted.txt")) {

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