package Pertemuan_01;

import java.util.Scanner; //untuk menginput angka

public class segitiga {
    public static void main(String[] args) {
        
    Scanner input = new Scanner(System.in); //memanggil input

        double alas, tinggi, luasSegitiga; 

        System.out.println("=== LUAS SEGITIGA ===");
        System.out.print("Masukkan alas segitiga: ");
        alas = input.nextDouble();
        System.out.print("Masukkan tinggi segitiga: ");
        tinggi = input.nextDouble();

        luasSegitiga = 0.5 * alas * tinggi;

        System.out.println("Luas segitiga = " + luasSegitiga);

    }
}
