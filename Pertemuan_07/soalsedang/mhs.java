package Pertemuan_07.soalsedang;

public class mhs {
    private String NIM;
    private String nama;
    private double nilaitgs;
    private double nilaiuts;
    private double nilaiuas;
    private double totaltgs;
    private double totaluts;
    private double totaluas;
    private double bobotakhir;

    public mhs(){
        NIM = "";
        nama = "";
        nilaitgs = 0;
        nilaiuts = 0;
        nilaiuas = 0;
        totaltgs = 0;
        totaluts = 0;
        totaluas = 0;
        bobotakhir = 0;
    }

    public void setNIM(String NIM){
        this.NIM = NIM;
    }
    public void setNama(String nama){
        this.nama = nama;
    }
    public void setNilaitgs(double nilaitgs){
        if(nilaitgs >= 0 && nilaitgs <= 100){
            this.nilaitgs = nilaitgs;
        } else{
            System.out.println("Nilai Tugas tidak valid");
        }
    }
    public void setNilaiuts(double nilaiuts){
        if(nilaiuts >= 0 && nilaiuts <= 100){
            this.nilaiuts = nilaiuts;
        } else {
            System.out.println("Nilai UTS tidak valid");
        }
    }
    public void setNilaiuas(double nilaiuas){
        if(nilaiuas >= 0 && nilaiuas <= 100){
            this.nilaiuas = nilaiuas;
        } else {
            System.out.println("Nilai UAS tidak valid");
        }
    }

    public void NilaiAkh(){
        totaltgs = nilaitgs * 0.30;
        totaluts = nilaiuts * 0.30;
        totaluas = nilaiuas * 0.40;

        bobotakhir = totaltgs + totaluts + totaluas;
    }

    public String status(){
        if(bobotakhir >= 60){
            return "LULUS";
        } else{
            return "TIDAK LULUS";
        }
    }

    public String getNIM(){
        return NIM;
    }
    public String getNama(){
        return nama;
    }
    public double getNilaitgs(){
        return nilaitgs;
    }
    public double getNilaiuts(){
        return nilaiuts;
    }
    public double getNilaiuas(){
        return nilaiuas;
    }
    public double getTotaltgs(){
        return totaltgs;
    }
    public double getTotaluts(){
        return totaluts;
    }
    public double getTotaluas(){
        return totaluas;
    }
    public double getBobotakhir(){
        return bobotakhir;
    }
}
