package Carwash.model;

public class Transaksi{

    private String customer;
    private String layanan;
    private String tanggal;
    private double total;

    public Transaksi (String customer,
                     String layanan,
                     String tanggal,
                     double total) {

        this.customer = customer;
        this.layanan = layanan;
        this.tanggal = tanggal;
        this.total = total;
    }

    public String getCustomer() {
        return customer;
    }

    public String getLayanan() {
        return layanan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public double getTotal() {
        return total;
    }
}
