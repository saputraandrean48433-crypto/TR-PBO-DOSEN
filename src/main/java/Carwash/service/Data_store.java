package Carwash.service;

import Carwash.model.Transaksi;
import Carwash.model.Customer;
import Carwash.model.Layanan;
import java.util.ArrayList;

public class Data_store {
    public static ArrayList<Layanan> layanans = new ArrayList<>();
    public static ArrayList<Customer> customers = new ArrayList<>();
    public static ArrayList<Transaksi> transaksis = new ArrayList<>();
    static {
        layanans.add(new Layanan("L001", "Cuci Biasa", 35000));
        layanans.add(new Layanan("L002", "Cuci standar", 60000));
        layanans.add(new Layanan("L003", "Cuci Premium", 85000));
    
        customers.add(new Customer( 
                "Rio",
                "08123456789",
                "4 Kali",
                "Selesai"));

        customers.add(new Customer(
                "Andi",
                "08234567890",
                "2 Kali",
                "Proses"));
    }
}