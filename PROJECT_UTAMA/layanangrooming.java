package PROJECT_UTAMA;

import java.util.Scanner;

//  CHILD 2
public class layanangrooming extends layanan {

    // ATRIBUT (khusus grooming)
    private int durasi;

    // CONSTRUCTOR
    public layanangrooming() {
        super();                    // panggil constructor parent
        setKategori("Grooming");    // kategori otomatis "Grooming"
        durasi = 0;
    }

    // METHOD UNTUK MEMILIH VARIAN GROOMING
    public void pilihVarian(Scanner in) {
        System.out.println("\n=== LAYANAN GROOMING ===");
        System.out.println("1. Grooming Basic - Rp 50.000");
        System.out.println("2. Grooming Lengkap - Rp 100.000");
        System.out.println("3. Grooming Kutu - Rp 60.000");
        System.out.println("4. Grooming Jamur & Scabies - Rp 60.000 ");
        System.out.print("Pilih layanan: ");
        int pilih = in.nextInt();
        in.nextLine();

        switch (pilih) {
            case 1:
                setNamaLayanan("Grooming Basic");
                setHarga(50000);
                durasi = 30;
                break;
            case 2:
                setNamaLayanan("Grooming Lengkap");
                setHarga(100000);
                durasi = 90;
                break;
            case 3:
                setNamaLayanan("Grooming Kutu");
                setHarga(60000);
                durasi = 45;
                break;
            case 4:
                setNamaLayanan("Grooming Jamur & Scabies");
                setHarga(60000);
                durasi = 45;
                break;
            default:
                setNamaLayanan("");
                setHarga(0);
                durasi = 0;
                break;
        }
    }

    // SETTER
    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    // GETTER
    public int getDurasi() {
        return this.durasi;
    }

    // OVERRIDE: tambah info durasi
    @Override
    public void tampilInfo() {
        super.tampilInfo();                                       // jalankan versi parent dulu
        System.out.println("Durasi: " + durasi + " menit");       // lalu tambah info khusus grooming
    }
}