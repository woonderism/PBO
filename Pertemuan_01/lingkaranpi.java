package Pertemuan_01;

import java.util.Scanner;

public class lingkaranpi {
    public static void main(String[] args) {
        
    Scanner input = new Scanner(System.in); //memanggil input
        
        double jariJari, kelilingLingkaran;

        System.out.println("=== KELILING LINGKARAN ===");
        System.out.print("Masukkan jari-jari: ");
        jariJari = input.nextDouble();

        kelilingLingkaran = 2 * Math.PI * jariJari;

        System.out.println("Keliling lingkaran = " + kelilingLingkaran);

        //tes commit
    }
}
