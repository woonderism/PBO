package PROJECT_UTAMA;

import java.util.Scanner;

//  PARENT 
public class layanan {

    // ATRIBUT
    private String kategori;
    private String namaLayanan;
    private int harga;

    // CONSTRUCTOR
    public layanan() {
        kategori = "";
        namaLayanan = "";
        harga = 0;
    }

    // SETTER
    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
    public void setNamaLayanan(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }
    public void setHarga(int harga) {
        this.harga = harga;
    }

    // GETTER
    public String getKategori() {
        return this.kategori;
    }
    public String getNamaLayanan() {
        return this.namaLayanan;
    }
    public int getHarga() {
        return this.harga;
    }

    // METHOD TAMPIL INFO (akan di-override oleh child)
    public void tampilInfo() {
        System.out.println("Kategori: " + kategori);
        System.out.println("Layanan: " + namaLayanan);
    }
}