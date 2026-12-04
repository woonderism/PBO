package Pertemuan_08;

// MULTILEVEL

class Orang {
    String nama;
    int umur;
}

// Level 2
class dokter extends Orang {
    String noSTR;
}

// Level 3
class Spesialis extends dokter {
    String bidang;
}

// Level 4
class DokterBedah extends Spesialis {
    int jumlahOperasi;
}

public class inherit_person {
     public static void main(String[] args) {
        
        DokterBedah surgeon = new DokterBedah();

        surgeon.nama = "dr. Andi";
        surgeon.umur = 40;
        surgeon.noSTR = "STR-12345";
        surgeon.bidang = "Bedah Jantung";
        surgeon.jumlahOperasi = 150;

        System.out.println("Nama           : " + surgeon.nama);
        System.out.println("Umur           : " + surgeon.umur);
        System.out.println("No. STR        : " + surgeon.noSTR);
        System.out.println("Bidang         : " + surgeon.bidang);
        System.out.println("Jumlah Operasi : " + surgeon.jumlahOperasi);
    }
}
