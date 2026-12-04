package Pertemuan_10;

public class ovovivipar extends hewan{
    public ovovivipar(String nama, String habitat, String jenisMakanan) {
        super(nama, habitat, jenisMakanan);
    }

    @Override
    public void infohewan() {
        System.out.println("\n=== HEWAN OVOVIVIPAR ===");
        System.out.println("Nama: " + getNama());
        System.out.println("Habitat: " + habitat);
        System.out.println("Jenis Makanan: " + getJenisMakanan());
        System.out.println("Cara Berkembang Biak: Bertelur dan Melahirkan");
    }
}