package Pertemuan_02;

import java.util.Scanner;

public class rumuslive {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int sisi, panjang, volume;

        System.out.println ("=== Volume Kubus ===");
        System.out.print ("Masukkan Panjang Sisi: ");
        panjang = input.nextInt();

        volume = panjang * panjang * panjang;

        System.out.print ("Volume Kubus = " + volume) ;


    }
}