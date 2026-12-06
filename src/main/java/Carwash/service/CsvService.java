
package Carwash.service;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class CsvService {

    private static final String DATA_FOLDER = "Data";

    // Mengambil lokasi file CSV
    private static Path getFilePath(String fileName) {
        return Paths.get(DATA_FOLDER, fileName);
    }

    // Membaca seluruh data CSV
    public static List<String[]> read(String fileName) {
        List<String[]> data = new ArrayList<>();
        Path path = getFilePath(fileName);

        try {
            if (!Files.exists(path)) {
                System.out.println("File tidak ditemukan: " + path);
                return data;
            }

            try (BufferedReader br = Files.newBufferedReader(
                    path, StandardCharsets.UTF_8)) {

                String line;

                while ((line = br.readLine()) != null) {
                    data.add(line.split(",", -1));
                }
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca CSV: " + e.getMessage());
        }

        return data;
    }

    // Menambahkan data baru ke CSV
    public static void add(String fileName, String[] row) {
        Path path = getFilePath(fileName);

        try {
            Files.createDirectories(path.getParent());

            try (BufferedWriter bw = Files.newBufferedWriter(
                    path,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND)) {

                bw.write(String.join(",", row));
                bw.newLine();
            }

            System.out.println("Data berhasil ditambahkan!");

        } catch (IOException e) {
            System.out.println("Gagal menambahkan data: " + e.getMessage());
        }
    }

    // Menyimpan ulang seluruh data CSV
    public static void write(String fileName, List<String[]> data) {
        Path path = getFilePath(fileName);

        try {
            Files.createDirectories(path.getParent());

            try (BufferedWriter bw = Files.newBufferedWriter(
                    path, StandardCharsets.UTF_8)) {

                for (String[] row : data) {
                    bw.write(String.join(",", row));
                    bw.newLine();
                }
            }

            System.out.println("Data berhasil disimpan!");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }
}
