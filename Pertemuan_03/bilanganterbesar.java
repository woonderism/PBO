package Pertemuan_03;

import java.util.Scanner;

public class bilanganterbesar {
   public static void main(String[] args){

    Scanner in = new Scanner(System.in);

    int pert, kedua;

        System.out.print("Masukkan bilangan pertama: ");
        pert = in.nextInt();
        System.out.print("Masukkan bilangan kedua: ");
        kedua = in.nextInt();

        if (pert > kedua) {
            System.out.println(
                "Bilangan terbesar adalah " + pert
            );
        } else if (kedua > pert) {
            System.out.println(
                "Bilangan terbesar adalah " + kedua
            );
        } else {
            System.out.println("Kedua bilangan sama besar.");
        }

    }
}