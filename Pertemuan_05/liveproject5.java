package Pertemuan_05;
import java.util.Scanner;

public class liveproject5 {

    static String service(int pil){
        switch(pil){
            case 1:
                return "Pemeriksaan";
            case 2:
                return "Vaksinasi";
            case 3:
                return "Grooming";
            default:
                return "Layanan tidak tersedia";
        }
    }

    static int biaya(int pil){
        switch(pil){
            case 1:
                return 75000;
            case 2:
                return 120000;
            case 3:
                return 50000;
            default:
                return 0;
        }
    }

    static String status(int pil){
        if ( pil >= 1 && pil <= 3 ){
            return "Dalam antrian";
        } else{
            return "Gagal terdaftar";
        }
    }

    static void data (
        String pemilik,
        String nohp,
        String member,
        String namapet,
        String jenis,
        String umur,
        String service,
        String status
    ){
        System.out.println("=================================");
        System.out.println("           Data Pasien");
        System.out.println("=================================");
        System.out.println("Nama Pemilik: " + pemilik);
        System.out.println("No. Telp: " + nohp);
        System.out.println("Membership [punya/tidak]: " + member);
        System.out.println("---------------------------------");
        System.out.println("Nama Hewan: " + namapet);
        System.out.println("Jenis Hewan: " + jenis);
        System.out.println("Umur: " + umur);
        System.out.println("---------------------------------");
        System.out.println("Layanan: " + service);
        System.out.println("Status: " + status);
        System.out.println("---------------------------------");
    }

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        String pemilik;
        String nohp; 
        String member;

        String namapet;
        String jenis;
        String umur; 
        
        String service;
        String status;

        int biaya, pil;

        System.out.println("========================================");
        System.out.println("            Animalus Clinic");
        System.out.println("========================================");
        System.out.println("              Pendaftaran");
        System.out.print("Nama Pemilik: "); pemilik = in.nextLine();
        System.out.print("No. Telp: "); nohp = in.nextLine();
        System.out.print("Membership [punya/tidak]: "); member = in.nextLine();
        System.out.println("----------------------------------------");
        System.out.print("Nama Hewan: "); namapet = in.nextLine();
        System.out.print("Jenis Hewan: "); jenis = in.nextLine();
        System.out.print("Umur Hewan: "); umur = in.nextLine();
        System.out.println("----------------------------------------");
        System.out.println("               Layanan");
        System.out.println("1. Pemeriksaan");
        System.out.println("2. Vaksinasi");
        System.out.println("3. Grooming");
        System.out.print("Silahkan pilih layanan [1-3]: "); pil = in.nextInt();
        
        service = service(pil);
        biaya = biaya(pil);
        status = status(pil);

        System.out.println(" ");

        if ( status(pil) == "Dalam antrian" ){
            System.out.println("Pendaftaran berhasil!");
        } else{
            System.out.println("Pendaftaran gagal...");
        }

        System.out.println(" ");

        data(pemilik, nohp, member, namapet, jenis, umur, service, status);

        System.out.print(" ");

        double diskon = 0.05;
        double persendiskon = diskon * 100;
        double jumdis = biaya(pil) * diskon;
        double bayar = biaya(pil) - jumdis;

        System.out.println("===== Struk =====");
        System.out.println("Biaya: Rp " + biaya(pil) );
        System.out.println("Diskon: " + persendiskon + "%" );
        System.out.println("Jumlah Diskon   : Rp " + jumdis);
        System.out.println("Total Bayar: Rp " + bayar);
    }
}