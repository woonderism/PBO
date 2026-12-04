package Pertemuan_04;

import java.util.Scanner;

public class quiz4 {
    static String pilayanan(int pilihan) {

        switch (pilihan) {
            case 1:
                return "Pemeriksaan basic";

            case 2:
                return "Vaksinasi";

            case 3:
                return "Medical check-up lengkap";

            case 4:
                return "Grooming";

            default:
                return "Layanan tidak tersedia";
        }
    }

    static int total(int pilay) {

        switch (pilay) {
            case 1:
                return 75000;

            case 2:
                return 120000;

            case 3:
                return 200000;

            case 4:
                return 50000;

            default:
                return 0;
        }
    }

     static void data(
            String pemilik,
            String noHp,
            String namapet,
            String jenis,
            String umur,
            String layanan,
            int harga,
            String status) {

        System.out.println("================================");
        System.out.println("           DATA PASIEN          ");
        System.out.println("================================");
        System.out.println("Nama Pemilik : " + pemilik);
        System.out.println("No. HP       : " + noHp);
        System.out.println("Nama Hewan   : " + namapet);
        System.out.println("Jenis Hewan  : " + jenis);
        System.out.println("Umur Hewan   : " + umur + " tahun");
        System.out.println("--------------------------------");
        System.out.println("Layanan      : " + layanan);
        System.out.println("Harga        : Rp " + harga);
        System.out.println("Status       : " + status);
        System.out.println("================================");
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        //data pemilik
        String pemilik;
        String noHp;

        //data hewan
        String namapet;
        String jenis;
        String umur;

        //layanan
        int harga;
        String layanan;
        int pilay;

        //validasi status
        String status;  

        System.out.println("================================");
        System.out.println("         Animalus Clinic        ");
        System.out.println("        Management System       ");
        System.out.println("================================");

        System.out.println(" ");

        System.out.println("=== Pendaftaran ===");
        System.out.print("Nama pemilik    : "); pemilik = in.nextLine();
        System.out.print("No. HP          : "); noHp = in.nextLine();
        System.out.print("Nama hewan      : "); namapet = in.nextLine();
        System.out.print("Jenis hewan     : "); jenis = in.nextLine();
        System.out.print("Umur hewan      : "); umur = in.nextLine();

        System.out.print(" ");

        System.out.println("=== Layanan ===");
        System.out.println("1. Pemeriksaan basic");
        System.out.println("2. Vaksinasi");
        System.out.println("3. Medical check-up lengkap");
        System.out.println("4. Grooming");
        System.out.print("Pilih Layanan [1-4]: "); pilay = in.nextInt();

        layanan = pilayanan(pilay);
        harga = total(pilay);

        System.out.println(" ");

        if (pilay >=1 && pilay <= 4){
            status = "Pendaftaran berhasil!";
        } else{
            status = "Pendaftaran gagal...";
        }

        System.out.println(" ");

        data(pemilik, noHp, namapet, jenis, umur, layanan, harga, status);
    }
}