// File: BuktiBerbahaya.java
package policeEvidence;

public class BuktiBerbahaya extends BarangBukti {
    // Barang berbahaya seperti Senjata Api, Sajam, atau Narkotika butuh proteksi ketat
    public BuktiBerbahaya(String namaBarang, double nilaiEstimasiRupiah) {
        super(namaBarang, nilaiEstimasiRupiah);
    }

    // 9. POLYMORPHISM (Method Overriding): Meningkatkan level keamanan otomatis
    @Override
    public int hitungLevelKeamanan() {
        return 3; // Level 3: Brankas Besi & Kunci Ganda
    }

    // 9. POLYMORPHISM (Method Overriding): Prosedur khusus barang berbahaya
    @Override
    public void tampilkanProsedurSegel() {
        System.out.println("Prosedur KRUSIAL: Wajib disimpan di brankas khusus berkunci kombinasi, akses dicatat Log!");
    }
}