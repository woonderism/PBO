package Pertemuan_07.soalmudah;

public class sisforbuku {
    
    String judul;
    String penulis;
    String tahunTerbit;

    public sisforbuku(){
        judul = "";
        penulis = "";
        tahunTerbit = "";
    }

    public static void tampilkanInfo(){
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul: Basis Data");
        System.out.println("Penulis: Mambo");
        System.out.println("Tahun Terbit: 2006");
        System.out.println(" ");
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul: Rekayasa Perangkat Lunak");
        System.out.println("Penulis: Mimi");
        System.out.println("Tahun Terbit: 2009");
    }

    public static void main(String[] args) {
        tampilkanInfo();
    }
}