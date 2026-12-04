package Pertemuan_07;

public class C_callframereference {
    public static void main(){
        int hargaAwal = 15000; // Variabel primitif menyimpan nilai secara langsung
        int hargaBaru = hargaAwal; // hargaBaru memperoleh salinan nilai hargaAwal

        hargaBaru = 20000;

        System.out.println("Harga awal: " + hargaAwal);
        System.out.println("Harga baru: " + hargaBaru);

        System.out.println();

        Pelanggan data1 = new Pelanggan("Lovia"); // Membuat object menggunakan keyword new

        Pelanggan data2 = data1;  // data2 menyalin referensi dari data1, merujuk pada object yg sama

        data2.nama = "Nisa";  // Mengubah nama melalui data2

        System.out.println("Nama melalui data1: " + data1.nama); // Perubahan dapat dilihat melalui kedua referensi
        System.out.println("Nama melalui data2: " + data2.nama);
    }
}

class Pelanggan {
    String nama;
    Pelanggan(String nama) {
        this.nama = nama;
    }
}
