package Pertemuan_07;

public class A_callingsequence {
    public static void main(String[] args){
        System.out.println("1. Proses pengiriman dimulai");
        prosesPaket();  // main() memanggil method proses paket
        System.out.println("4. Proses pengiriman selesai");
    }

    static void prosesPaket() { // Method dipanggil dari main()
        System.out.println("2. Paket sedang diproses");
        kirimBarang(); // Method prosesPaket memanggil method pengiriman
        System.out.println("3. Paket berhasil diproses"); // Baris ini dijalankan setelah kirimBarang selesai

    }

    static void kirimBarang() { // Method dipanggil dari prosesPaket
        System.out.println("Barang sedang dikirim");
    }
}