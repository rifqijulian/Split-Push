import java.io.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FileSplitQueue {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nama file input: ");
        String fileName = scanner.nextLine();

        System.out.print("Masukkan jumlah baris per file: ");
        int linesPerFile = scanner.nextInt();

        Queue<String> queue = new LinkedList<>();

        // Membaca file dan memasukkan ke Queue
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                queue.add(line);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file!");
            scanner.close();
            return;
        }

        int fileCount = 1;

        // Memotong file menggunakan Queue
        while (!queue.isEmpty()) {
            try (BufferedWriter writer = new BufferedWriter(
                    new FileWriter("output_part_" + fileCount + ".txt"))) {

                for (int i = 0; i < linesPerFile && !queue.isEmpty(); i++) {
                    writer.write(queue.poll());
                    writer.newLine();
                }

                System.out.println("output_part_" + fileCount + ".txt dibuat");
                fileCount++;

            } catch (IOException e) {
                System.out.println("Gagal menulis file output");
            }
        }

        scanner.close();
    }
}
