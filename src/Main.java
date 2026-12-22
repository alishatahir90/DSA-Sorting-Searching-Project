import java.io.*;

public class Main {

    public static void main(String[] args) {

        String file = "retail_combined.csv";ss

        try (BufferedReader br =
                new BufferedReader(new FileReader(file))) {

            String header = sSsbr.readLine();
            int columns = 1;

            for (int i = 0; i < header.length(); i++) {
                if (header.charAt(i) == ',') {
                    columns++;
                }
            }

            long rows = 0;

            while (br.readLine() != null) {
                rows++;
            }

            System.out.println("Combined Dataset Verified!");
            System.out.println("Total Rows: " + rows);
            System.out.println("Total Columns: " + columns);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}