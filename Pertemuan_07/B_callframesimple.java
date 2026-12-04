package Pertemuan_07;

public class B_callframesimple {
    public static void main(String[] args) {
        int jumlahBarang = 15; // Variabel lokal milik method main()
        System.out.println("Jumlah barang di gudang: " + jumlahBarang);
        cekBarang(); // Memanggil method cekBarang()
        System.out.println("Jumlah barang setelah pengecekan: " + jumlahBarang); // Nilai jumlahBarang di main() tetap 15
    }

    static void cekBarang() {
        int stok = 30; // Variabel stok di method ini berbeda dari variabel main()
        System.out.println("Jumlah stok yang diperiksa: " + stok);
    }
}
