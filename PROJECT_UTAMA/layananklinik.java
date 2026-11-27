package PROJECT_UTAMA;

import java.util.Scanner;

//  CHILD 1
public class layananklinik extends layanan {

    // ATRIBUT (khusus klinik)
    private String dokter;

    // CONSTRUCTOR
    public layananklinik() {
        super();                // panggil constructor parent
        setKategori("Klinik");  // kategori otomatis "Klinik"
        dokter = "";
    }

    // METHOD UNTUK MEMILIH LAYANAN KLINIK
    public void pilihLayanan(Scanner in) {
        System.out.println("\n=== LAYANAN KLINIK ===");
        System.out.println("1. Pemeriksaan Umum - Rp 75.000");
        System.out.println("2. Vaksinasi - Rp 120.000");
        System.out.println("3. Kebiri Kucing < 4kg - Rp 350.000");
        System.out.println("4. Steril Kucing < 4kg - Rp 470.000");
        System.out.print("Pilih layanan: ");
        int pilih = in.nextInt();
        in.nextLine();

        switch (pilih) {
            case 1:
                setNamaLayanan("Pemeriksaan Umum");   // setter warisan dari layanan
                setHarga(75000);
                break;
            case 2:
                setNamaLayanan("Vaksinasi");
                setHarga(120000);
                break;
            case 3:
                setNamaLayanan("Kebiri Kucing");
                setHarga(350000);
                break;
            case 4:
                setNamaLayanan("Steril Kucing");
                setHarga(470000);
                break;
            default:
                setNamaLayanan("");
                setHarga(0);
                break;
        }
    }

    // METHOD UNTUK MEMILIH DOKTER
    public void pilihDokter(Scanner in) {
        System.out.println("\n=== PILIH DOKTER ===");
        System.out.println("1. drh. Andi");
        System.out.println("2. drh. Sinta");
        System.out.println("3. drh. Rina");
        System.out.print("Pilih dokter: ");
        int pilih = in.nextInt();
        in.nextLine();

        switch (pilih) {
            case 1:
                dokter = "drh. Andi";
                break;
            case 2:
                dokter = "drh. Sinta";
                break;
            case 3:
                dokter = "drh. Rina";
                break;
            default:
                dokter = "Tidak ada dokter dipilih";
                break;
        }
    }

    // SETTER
    public void setDokter(String dokter) {
        this.dokter = dokter;
    }

    // GETTER
    public String getDokter() {
        return this.dokter;
    }

    // OVERRIDE: tambah info dokter
    @Override
    public void tampilInfo() {
        super.tampilInfo();                          // jalankan versi parent dulu
        System.out.println("Dokter: " + dokter);     // lalu tambah info khusus klinik
    }
}