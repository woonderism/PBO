package Pertemuan_01;

import java.util.Scanner; //untuk menginput angka

public class lingkaran {
    public static void main(String[] args) {
        
    Scanner input = new Scanner(System.in); //memanggil input
        
        double jariJari, kelilingLingkaran;

        System.out.println("=== KELILING LINGKARAN ===");
        System.out.print("Masukkan jari-jari: ");
        jariJari = input.nextDouble();

        kelilingLingkaran = 2 * 3.14 * jariJari;

        System.out.println("Keliling lingkaran = " + kelilingLingkaran);

    }
}
