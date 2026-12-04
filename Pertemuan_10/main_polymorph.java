package Pertemuan_10;

import java.util.Scanner;

public class main_polymorph {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        hewan bertelur, melahirkan, both;

        // INPUT HEWAN OVIPAR
        System.out.println("=== Hewan Ovipar ===");
        System.out.print("Nama hewan: "); String nama1 = in.nextLine();
        System.out.print("Habitat: "); String habitat1 = in.nextLine();
        System.out.print("Jenis makanan: "); String makanan1 = in.nextLine();

        bertelur = new ovipar(nama1, habitat1, makanan1);

        // INPUT HEWAN VIVIPAR
        System.out.println("\n=== Hewan Vivipar ===");
        System.out.print("Nama hewan: "); String nama2 = in.nextLine();
        System.out.print("Habitat: "); String habitat2 = in.nextLine();
        System.out.print("Jenis makanan: "); String makanan2 = in.nextLine();

        melahirkan = new vivipar(nama2, habitat2, makanan2);

        // INPUT HEWAN OVOVIVIPAR
        System.out.println("\n=== Hewan Ovovivipar ===");
        System.out.print("Nama hewan: "); String nama3 = in.nextLine();
        System.out.print("Habitat: "); String habitat3 = in.nextLine();
        System.out.print("Jenis makanan: "); String makanan3 = in.nextLine();

        both = new ovovivipar(nama3, habitat3, makanan3);

        // MENAMPILKAN DATA HEWAN
        System.out.println("\nData berhasil disimpan. . .");
        bertelur.infohewan();
        melahirkan.infohewan();
        both.infohewan();
    }
}