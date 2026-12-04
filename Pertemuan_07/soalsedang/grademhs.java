package Pertemuan_07.soalsedang;

import java.util.Scanner;

public class grademhs {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        mhs mhs = new mhs();

        System.out.println("=== Nilai Mahasiswa ===");
        System.out.print("NIM: "); mhs.setNIM(in.nextLine());
        System.out.print("Nama: "); mhs.setNama(in.nextLine());
        System.out.print("Nilai Tugas: "); mhs.setNilaitgs(in.nextDouble());
        System.out.print("Nilai UTS: "); mhs.setNilaiuts(in.nextDouble());
        System.out.print("Nilai UAS: "); mhs.setNilaiuas(in.nextDouble());

        mhs.NilaiAkh();

        System.out.println(" ");

        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM: " + mhs.getNIM());
        System.out.println("Nama: " + mhs.getNama());
        System.out.println("Nilai Tugas: " + mhs.getNilaitgs());
        System.out.println("Nilai UTS: " + mhs.getNilaiuts());
        System.out.println("Nilai UAS: " + mhs.getNilaiuas());
        System.out.println(" ");
        System.out.println("Nilai Akhir: " + mhs.getBobotakhir());
        System.out.println("Status: " + mhs.status());
    }
}
