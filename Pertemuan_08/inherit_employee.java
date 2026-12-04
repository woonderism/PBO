package Pertemuan_08;

// HIERARCHICAL

class Pegawai {
    int gaji = 8000000;
}

// Sub Class 1
class Dokter extends Pegawai {
    int tunjangan = 5000000;
}

// Sub Class 2
class Perawat extends Pegawai {
    int uangShift = 1500000;
}

// Sub Class 3
class Apoteker extends Pegawai {
    int bonus = 1000000;
}

public class inherit_employee {
    public static void main(String[] args) {
        
        Dokter doc = new Dokter();
        Perawat hn = new Perawat();
        Apoteker apt = new Apoteker();

        System.out.println("Dokter Umum di RS");
        System.out.println("Gaji      : " + doc.gaji);
        System.out.println("Tunjangan : " + doc.tunjangan);

        System.out.println("\nPerawat di RS");
        System.out.println("Gaji      : " + hn.gaji);
        System.out.println("Uang Shift: " + hn.uangShift);

        System.out.println("\nApoteker di RS");
        System.out.println("Gaji      : " + apt.gaji);
        System.out.println("Bonus     : " + apt.bonus);
    }
}