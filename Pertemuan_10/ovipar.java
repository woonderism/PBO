package Pertemuan_10;

public class ovipar extends hewan {
    public ovipar(String nama, String habitat, String jenisMakanan) {
        super(nama, habitat, jenisMakanan);
    }

    @Override
    public void infohewan() {
        System.out.println("\n=== HEWAN OVIPAR ===");
        System.out.println("Nama: " + getNama());
        System.out.println("Habitat: " + habitat);
        System.out.println("Jenis Makanan: " + getJenisMakanan());
        System.out.println("Cara Berkembang Biak: Bertelur");
    }
}
