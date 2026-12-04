package Project_Akhir;

public class pasien {

    // ATRIBUT
    private String pemilik;
    private String nohp;
    private String member;
    private String namapet;
    private String jenis;
    private String umur;

    // CONSTRUCTOR
    public pasien() {
        pemilik = "";
        nohp = "";
        member = "tidak";
        namapet = "";
        jenis = "";
        umur = "";
    }

    // SETTER
    public void setPemilik(String pemilik) {
        this.pemilik = pemilik;
    }
    public void setNohp(String nohp) {
        this.nohp = nohp;
    }
    public void setMember(String member) {
        this.member = member;
    }
    public void setNamapet(String namapet) {
        this.namapet = namapet;
    }
    public void setJenis(String jenis) {
        this.jenis = jenis;
    }
    public void setUmur(String umur) {
        this.umur = umur;
    }

    // GETTER
    public String getPemilik() {
        return pemilik;
    }
    public String getNohp() {
        return nohp;
    }
    public String getMember() {
        return member;
    }
    public String getNamapet() {
        return namapet;
    }
    public String getJenis() {
        return jenis;
    }
    public String getUmur() {
        return umur;
    }
}