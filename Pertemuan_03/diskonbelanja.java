package Pertemuan_03;

import java.util.Scanner;

public class diskonbelanja {
    public static void main(String[] args){

    Scanner in = new Scanner(System.in);

    double diskon;

    System.out.print("Masukkan total belanja: ");
    double total = in.nextDouble();

    if (total >= 50000){
        diskon = 0.20;
    } else if(total >= 25000){
        diskon = 0.10;
    } else {
        diskon = 0.0;
    }

    double besardis = total * diskon;
    double bayar = total - besardis;

    System.out.println("=== STRUK PEMBAYARAN ===");
    System.out.println("Total Pembelian : Rp " + total);
    System.out.println("Diskon          : " + (diskon * 100) + "%");
    System.out.println("Jumlah Diskon   : Rp " + besardis);
    System.out.println("Total Bayar     : Rp " + bayar);

    }
}
