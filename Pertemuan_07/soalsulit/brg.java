package Pertemuan_07.soalsulit;

public class brg {
    private String kode;
    private String namabrg;
    private int stok;

    public brg(){
        kode = "";
        namabrg = "";
        stok = 0;
    }

    public void setKode(String kode){
        this.kode = kode;
    }
    public void setNamabrg(String namabrg){
        this.namabrg = namabrg;
    }
    public void setStok(int stok){
        this.stok = stok;
    }

    public void tambahstok(int jumlah){
        if(jumlah <= 0){
            jumlah = stok + 1;
        } else{
            
        }
    }
}
