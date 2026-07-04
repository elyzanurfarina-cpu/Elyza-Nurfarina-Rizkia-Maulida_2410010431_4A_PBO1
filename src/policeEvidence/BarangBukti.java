// File: BarangBukti.java
package policeEvidence;

public class BarangBukti {
    // 7. ENCAPSULATION: Atribut private & protected
    private String namaBarang;
    protected double nilaiEstimasiRupiah;
    private String idSlotGudang;
    private String nomorKasus;

    // 4. CONSTRUCTOR
    public BarangBukti(String namaBarang, double nilaiEstimasiRupiah) {
        this.namaBarang = namaBarang;
        this.nilaiEstimasiRupiah = nilaiEstimasiRupiah;
    }

    // 6. ACCESSOR (Getter)
    public String getNamaBarang() { return namaBarang; }
    public double getNilaiEstimasiRupiah() { return nilaiEstimasiRupiah; }
    public String getIdSlotGudang() { return idSlotGudang; }
    public String getNomorKasus() { return nomorKasus; }

    // 5. MUTATOR (Setter)
    public void setIdSlotGudang(String idSlotGudang) { this.idSlotGudang = idSlotGudang; }
    public void setNomorKasus(String nomorKasus) { this.nomorKasus = nomorKasus; }

    // 9. POLYMORPHISM: Method awal untuk menentukan tingkat keamanan simpan
    public int hitungLevelKeamanan() {
        return 1; // Level 1: Standar / Rak Terbuka
    }

    public void tampilkanProsedurSegel() {
        System.out.println("Prosedur: Bungkus dengan plastik transparan dan tempel sticker segel kuning Polri.");
    }
}