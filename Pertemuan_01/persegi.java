package Pertemuan_01;

import java.util.Scanner; //untuk menginput angka

public class persegi {
    public static void main(String[] args) {

    Scanner input = new Scanner(System.in); //memanggil input

        double panjang, lebar, luasPersegiPanjang;

        System.out.println("=== LUAS PERSEGI PANJANG ===");
        System.out.print("Masukkan panjang: ");
        panjang = input.nextDouble();
        System.out.print("Masukkan lebar: ");
        lebar = input.nextDouble();

        luasPersegiPanjang = panjang * lebar;

        System.out.println("Luas persegi panjang = " + luasPersegiPanjang);

    }
}
