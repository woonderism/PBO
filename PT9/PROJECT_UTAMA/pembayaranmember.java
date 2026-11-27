package PROJECT_UTAMA;

//  CHILD
public class pembayaranmember extends pembayaran {

    // CONSTRUCTOR
    public pembayaranmember() {
        super();
    }

    // METHOD UNTUK MENGHITUNG PEMBAYARAN (diskon member 5%)
    public void hitungPembayaranMember(int biaya) {
        this.biaya = biaya;
        diskon = 0.05;
        jumlahDiskon = this.biaya * diskon;
        totalBayar = this.biaya - jumlahDiskon;
    }
}