package Pertemuan_08;

// HIERARCHICAL

class Buah {
    String nama;

    void tampilNama() {
        System.out.println("Nama Buah : " + nama);
    }
}

// Sub Class 1
class BuahLokal extends Buah {
    String provinsi;
}

// Sub Class 2
class BuahImpor extends Buah {
    String negara;
}

public class inherit_fruit {
    public static void main(String[] args) {
        
        BuahLokal lokal = new BuahLokal();
        BuahImpor impor = new BuahImpor();

        lokal.nama = "Apel";
        lokal.provinsi = "Jawa Timur";
        System.out.println("=== Buah Lokal ===");
        lokal.tampilNama();
        System.out.println("Provinsi  : " + lokal.provinsi);

        impor.nama = "Anggur Muscat";
        impor.negara = "Jepang";
        System.out.println("\n=== Buah Impor ===");
        impor.tampilNama();
        System.out.println("Negara    : " + impor.negara);
    }
}
