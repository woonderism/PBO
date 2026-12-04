package Pertemuan_10;

public class hewan {
    private String nama;
    protected String habitat;
    private String jenisMakanan;

    public hewan(String nama, String habitat, String jenisMakanan) {
        this.nama = nama;
        this.habitat = habitat;
        this.jenisMakanan = jenisMakanan;
    }

    public String getNama() {
        return nama;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    public void infohewan() {
        System.out.println("Informasi Hewan:");
        System.out.println("Nama: " + nama);
        System.out.println("Habitat: " + habitat);
        System.out.println("Jenis Makanan: " + jenisMakanan);
    }
}