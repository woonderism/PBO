package Pertemuan_10;

public class vivipar extends hewan {
    public vivipar(String nama, String habitat, String jenisMakanan) {
        super(nama, habitat, jenisMakanan);
    }

    @Override
    public void infohewan() {
        System.out.println("\n=== HEWAN VIVIPAR ===");
        System.out.println("Nama: " + getNama());
        System.out.println("Habitat: " + habitat);
        System.out.println("Jenis Makanan: " + getJenisMakanan());
        System.out.println("Cara Berkembang Biak: Melahirkan");
    }
}