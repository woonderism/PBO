package Pertemuan_03;

import java.util.Scanner;

public class ganjilgenap {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in);

        System.out.println("=== Cek Ganjil Genap ===");
        System.out.print("Masukkan Angka: ");
        int angka = in.nextInt();

        if (angka % 2 == 0){
            System.out.print("Bilangan " + angka + " adalah bilangan Genap");
        } else {
            System.out.print("Bilangan " + angka + " adalah bilangan Ganjil");
        }

    }
}
