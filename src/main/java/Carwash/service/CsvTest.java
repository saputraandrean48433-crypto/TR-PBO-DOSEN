
package Carwash.service;

import java.util.Arrays;
import java.util.List;

public class CsvTest {

    public static void main(String[] args) {

        System.out.println("=== TEST DATABASE CARWASH ===");

        List<String[]> users =
                CsvService.read("users.csv");

        System.out.println("\nDATA USERS:");

        for (String[] user : users) {
            System.out.println(Arrays.toString(user));
        }

        List<String[]> pelanggan =
                CsvService.read("pelanggan.csv");

        System.out.println("\nDATA PELANGGAN:");

        for (String[] p : pelanggan) {
            System.out.println(Arrays.toString(p));
        }

        System.out.println("\n=== TEST SELESAI ===");
    }
}
