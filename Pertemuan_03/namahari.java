package Pertemuan_03;

import java.util.Scanner;

public class namahari {
    public static void main(String[] args){

        Scanner in = new Scanner(System.in);

        System.out.println("=== PROGRAM PENENTU HARI ===");
        System.out.println("0 = Minggu");
        System.out.println("1 = Senin");
        System.out.println("2 = Selasa");
        System.out.println("3 = Rabu");
        System.out.println("4 = Kamis");
        System.out.println("5 = Jumat");
        System.out.println("6 = Sabtu");
        System.out.print("Masukkan kode hari: ");
        int pilih = in.nextInt();

        switch (pilih) {
            case 0:
                System.out.print("Hari: Minggu");
                break;

            case 1:
                System.out.print("Hari: Senin");
                break;

            case 2:
                System.out.print("Hari: Selasa");
                break;
                
            case 3:
                System.out.print("Hari: Rabu");
                break;

            case 4:
                System.out.print("Hari: Kamis");
                break;

            case 5:
                System.out.print("Hari: Jum'at");
                break;

            case 6:
                System.out.print("Hari: Sabtu");
                break;

            default:
                System.out.print("Kode tidak valid...");
        }

    }
}