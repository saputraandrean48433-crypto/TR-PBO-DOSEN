package Carwash.model;
import Carwash.service.Data_store;
public class Customer {

    private String nama;
    private String noHp;
    private String cuci;
    private String status;

    public Customer(String nama, String noHp, String cuci, String status) {
        this.nama = nama;
        this.noHp = noHp;
        this.cuci = cuci;
        this.status = status;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getCuci() {
        return cuci;
    }

    public void setCuci(String cuci) {
        this.cuci = cuci;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}