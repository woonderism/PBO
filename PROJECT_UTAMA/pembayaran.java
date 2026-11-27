package PROJECT_UTAMA;

//  PARENT 
public class pembayaran {

    // ATRIBUT (protected supaya bisa dipakai child)
    protected int biaya;
    protected double diskon;
    protected double jumlahDiskon;
    protected double totalBayar;

    // CONSTRUCTOR
    public pembayaran() {
        biaya = 0;
        diskon = 0;
        jumlahDiskon = 0;
        totalBayar = 0;
    }

    // METHOD UNTUK MENGHITUNG PEMBAYARAN (tanpa diskon)
    public void hitungPembayaran(int biaya) {
        this.biaya = biaya;
        diskon = 0;
        jumlahDiskon = this.biaya * diskon;
        totalBayar = this.biaya - jumlahDiskon;
    }

    // GETTER
    public int getBiaya() {
        return biaya;
    }
    public double getDiskon() {
        return diskon;
    }
    public double getJumlahDiskon() {
        return jumlahDiskon;
    }
    public double getTotalBayar() {
        return totalBayar;
    }

}