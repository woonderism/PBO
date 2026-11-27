package PROJECT_UTAMA;

import java.util.Scanner;

public class mainclinic {

    // STATIC VARIABLE (Slide 9, 26) Hanya ada 1 salinan di static space (heap), dipakai bersama.
    static int jumlahPendaftaran = 0;

    // STATIC METHOD (Slide 9) Bisa dipanggil langsung tanpa membuat objek.
    static void tampilJumlahPendaftaran() {
        System.out.println("Total pendaftaran berhasil: " + jumlahPendaftaran);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        pasien pasien = new pasien();
        layananklinik lk = new layananklinik();
        layanangrooming lg = new layanangrooming();
        pembayaranmember pembayaran = new pembayaranmember();

        // PENAMPUNG DATA LAYANAN YANG DIPILIH
        String namaLayanan = "";
        int harga = 0;

        int menu, member, kategori = 0;

        int sudahDaftar = 0;

        do {
            System.out.println("\n=================================");
            System.out.println("        ANIMALUS CLINIC");
            System.out.println("=================================");
            System.out.println("1. Daftar Pasien");
            System.out.println("2. Lihat Data Pendaftaran");
            System.out.println("3. Lihat Struk Pembayaran");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            menu = in.nextInt();
            in.nextLine();

            switch (menu) {
                case 1:
                    // OBJECT CREATION + GARBAGE COLLECTION (Slide 27, 32)
                    // Objek baru dibuat di heap setiap pendaftaran baru.
                    // Objek lama tidak ditunjuk variabel mana pun lagi, jadi otomatis dibersihkan oleh garbage collector.
                    pasien = new pasien();
                    lk = new layananklinik();
                    lg = new layanangrooming();
                    pembayaran = new pembayaranmember();

                    // RESET PENAMPUNG
                    namaLayanan = "";
                    harga = 0;

                    // INPUT DATA PASIEN
                    System.out.println("\n=== DATA PEMILIK ===");
                    System.out.print("Nama pemilik: "); pasien.setPemilik(in.nextLine());
                    System.out.print("Nomor HP: "); pasien.setNohp(in.nextLine());
                    System.out.println("Membership: ");
                    System.out.println("1. Punya");
                    System.out.println("2. Tidak");
                    System.out.print("Pilih [1/2]: "); member = in.nextInt();
                    in.nextLine();

                    if (member == 1) {
                        pasien.setMember("Punya");
                    } else {
                        pasien.setMember("Tidak");
                    }

                    System.out.println("\n=== DATA HEWAN ===");
                    System.out.print("Nama hewan: "); pasien.setNamapet(in.nextLine());
                    System.out.print("Jenis hewan: "); pasien.setJenis(in.nextLine());
                    System.out.print("Umur hewan: "); pasien.setUmur(in.nextLine());

                    // PILIH KATEGORI
                    System.out.println("\n=== PILIH KATEGORI ===");
                    System.out.println("1. Klinik");
                    System.out.println("2. Grooming");
                    System.out.print("Pilih kategori: "); kategori = in.nextInt();
                    in.nextLine();

                    switch (kategori) {
                        case 1:
                            lk.pilihLayanan(in);                       // <-- DIPERBAIKI (huruf L besar)

                            if (lk.getHarga() > 0) {                   // <-- DIPERBAIKI (getHarga, bukan getBiaya)
                                lk.pilihDokter(in);                    // pilih dokter ada di child
                                namaLayanan = lk.getNamaLayanan();     // getter warisan dari layanan
                                harga = lk.getHarga();
                            }
                            break;

                        case 2:
                            lg.pilihVarian(in);                        // menu grooming ada di child

                            if (lg.getHarga() > 0) {
                                namaLayanan = lg.getNamaLayanan();     // getter warisan dari layanan
                                harga = lg.getHarga();
                            }
                            break;

                        default:
                            break;
                    }

                    // CEK PILIHAN DAN HITUNG PEMBAYARAN
                    if (harga > 0) {
                        if (member == 1) {
                            pembayaran.hitungPembayaranMember(harga);  // method milik child
                        } else {
                            pembayaran.hitungPembayaran(harga);        // method warisan parent
                        }
                        sudahDaftar = 1;
                        jumlahPendaftaran++;          // ubah static variable
                        System.out.println("\nPendaftaran berhasil!");
                        tampilJumlahPendaftaran();    // panggil static method
                    } else {
                        sudahDaftar = 0;
                        System.out.println("\nPendaftaran gagal!");
                    }
                    break;

                case 2:
                    // DATA PENDAFTARAN
                    if (sudahDaftar == 1) {
                        System.out.println("\n=================================");
                        System.out.println("          DATA PASIEN");
                        System.out.println("=================================");
                        System.out.println("Nama Pemilik: " + pasien.getPemilik());
                        System.out.println("No. Telp: " + pasien.getNohp());
                        System.out.println("Membership: " + pasien.getMember());
                        System.out.println("---------------------------------");
                        System.out.println("Nama Hewan: " + pasien.getNamapet());
                        System.out.println("Jenis Hewan: " + pasien.getJenis());
                        System.out.println("Umur: " + pasien.getUmur());
                        System.out.println("---------------------------------");

                        // TAMPIL INFO LAYANAN (memakai method hasil override)
                        if (kategori == 1) {                           // <-- DIPERBAIKI (== bukan <=)
                            lk.tampilInfo();      // versi override milik layananklinik
                        } else {
                            lg.tampilInfo();      // versi override milik layanangrooming
                        }

                        System.out.println("Status: Dalam antrian");
                        System.out.println("---------------------------------");
                        System.out.println("Biaya: Rp " + pembayaran.getBiaya());
                        System.out.println("Diskon: " + (pembayaran.getDiskon() * 100) + "%");
                        System.out.println("Jumlah Diskon: Rp " + pembayaran.getJumlahDiskon());
                        System.out.println("Total Bayar: Rp " + pembayaran.getTotalBayar());
                        System.out.println("=================================");

                    } else {
                        System.out.println("Belum ada pendaftaran berhasil.");
                    }
                    break;

                case 3:
                    // STRUK PEMBAYARAN
                    if (sudahDaftar == 1) {
                        System.out.println("\n=================================");
                        System.out.println("       STRUK PEMBAYARAN");
                        System.out.println("        ANIMALUS CLINIC");
                        System.out.println("=================================");
                        System.out.println("Nama Pemilik: " + pasien.getPemilik());
                        System.out.println("Nama Hewan: " + pasien.getNamapet());
                        System.out.println("Layanan: " + namaLayanan);
                        System.out.println("---------------------------------");
                        System.out.println("Biaya: Rp" + pembayaran.getBiaya());
                        System.out.println("Diskon: " + (pembayaran.getDiskon() * 100) + "%");
                        System.out.println("Jumlah Diskon: Rp " + pembayaran.getJumlahDiskon());
                        System.out.println("Total Bayar: Rp " + pembayaran.getTotalBayar());
                        System.out.println("=================================");
                    } else {
                        System.out.println("Belum ada pembayaran.");
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih telah memilih Animalus Clinic! <3");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
                    break;
            }
        } while (menu != 4);
    }
}