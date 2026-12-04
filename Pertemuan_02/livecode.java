package Pertemuan_02;

import java.util.Scanner;

public class livecode {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int sisi, volume;

        System.out.println("=== Kubus ===");
        System.out.print("Masukkan sisi: ");
        sisi = input.nextInt();

        volume = sisi * sisi * sisi;

        System.out.println("Volume Kubus adalah " + volume);

        input.close(); //kalau error pakai ini, tapi kalau aman gapapaa
    }
}