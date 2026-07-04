// File: Main.java
package policeEvidence;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 12. IO SEDERHANA: Scanner
        Scanner input = new Scanner(System.in);
        
        // 13. ARRAY: Menyimpan status 5 slot loker barang bukti (false = kosong, true = terisi)
        boolean[] slotLokerTerisi = new boolean[5]; 
        
        // 13. ARRAY OBJECT: Menyimpan objek barang bukti berdasarkan nomor loker
        BarangBukti[] gudangBukti = new BarangBukti[5];

        System.out.println("===========================================");
        System.out.println("  POLICE EVIDENCE MANAGEMENT SYSTEM (PEMS) ");
        System.out.println("===========================================");

        // 11. PERULANGAN: Menu Utama
        boolean sistemAktif = true;
        while (sistemAktif) {
            System.out.println("\n--- MONITORING RUANG LOGISTIK ---");
            System.out.println("1. Input Barang Bukti Baru");
            System.out.println("2. Cek Peta Denah Loker Gudang");
            System.out.println("3. Tampilkan Laporan Inventaris");
            System.out.println("4. Keluar Sistem");
            System.out.print("Pilih Menu (1-4): ");

            // 14. ERROR HANDLING: Menangkap error input huruf
            try {
                int menu = input.nextInt();
                input.nextLine(); // Clear buffer

                // 10. SELEKSI: Switch-Case Menu
                switch (menu) {
                    case 1:
                        System.out.print("\nMasukkan Kode/Nomor Kasus (cth: LP/01/2026): ");
                        String noKasus = input.nextLine();

                        System.out.print("Masukkan Nama/Deskripsi Barang Bukti: ");
                        String namaBarang = input.nextLine();

                        System.out.println("Pilih Jenis Barang Bukti:");
                        System.out.println("1. Bukti Umum (Dokumen/Elektronik/Kendaraan)");
                        System.out.println("2. Bukti Berbahaya (Senpi/Sajam/Zat Terlarang)");
                        System.out.print("Pilihan (1-2): ");
                        int jenis = input.nextInt();

                        // 2. OBJECT: Deklarasi objek Polymorphism
                        BarangBukti buktiBaru;

                        // 10. SELEKSI: If-Else penentuan jenis objek
                        if (jenis == 1) {
                            buktiBaru = new BuktiUmum(namaBarang, 0); 
                        } else if (jenis == 2) {
                            buktiBaru = new BuktiBerbahaya(namaBarang, 0);
                        } else {
                            System.out.println("Pilihan tidak valid! Input dibatalkan.");
                            break;
                        }

                        buktiBaru.setNomorKasus(noKasus); // Menggunakan Mutator

                        // Tampilkan denah loker saat ini
                        System.out.println("\nStatus Loker Penyimpanan Saat Ini:");
                        for (int i = 0; i < slotLokerTerisi.length; i++) {
                            String status = slotLokerTerisi[i] ? "[TERISI]" : "[KOSONG]";
                            System.out.println("Loker No. " + (i + 1) + " : " + status);
                        }

                        System.out.print("Alokasikan ke Nomor Loker (1-5): ");
                        int noLoker = input.nextInt();

                        // Validasi batas Array
                        if (noLoker < 1 || noLoker > 5) {
                            System.out.println("Nomor loker di luar jangkauan!");
                            break;
                        }

                        // 10. SELEKSI: Cek ketersediaan indeks array
                        if (slotLokerTerisi[noLoker - 1] == false) {
                            slotLokerTerisi[noLoker - 1] = true;
                            buktiBaru.setIdSlotGudang("LOKR-0" + noLoker);
                            gudangBukti[noLoker - 1] = buktiBaru; // Simpan objek ke array

                            System.out.println("\n=== DATA BARANG BUKTI BERHASIL DISIMPAN ===");
                            System.out.println("No Kasus     : " + buktiBaru.getNomorKasus()); // Accessor
                            System.out.println("Nama Barang  : " + buktiBaru.getNamaBarang());
                            System.out.println("Lokasi Loker : " + buktiBaru.getIdSlotGudang());
                            
                            // Eksekusi fungsi Polymorphism otomatis
                            System.out.println("Level Bahaya : Level " + buktiBaru.hitungLevelKeamanan());
                            buktiBaru.tampilkanProsedurSegel();
                            System.out.println("===========================================");
                        } else {
                            System.out.println("\nMaaf, Loker Nomor " + noLoker + " Sudah Terisi Barang Bukti Lain!");
                        }
                        break;

                    case 2:
                        System.out.println("\n--- STATUS SISTEM MAP GUDANG POLRES ---");
                        for (int i = 0; i < slotLokerTerisi.length; i++) {
                            String status = slotLokerTerisi[i] ? "[X] Disegel Kasus" : "[O] Kosong Siap Pakai";
                            System.out.println("Loker " + (i + 1) + " : " + status);
                        }
                        break;

                    case 3:
                        System.out.println("\n--- LAPORAN INVENTARIS BARANG BUKTI AKTIF ---");
                        boolean adaBarang = false;
                        for (int i = 0; i < gudangBukti.length; i++) {
                            if (gudangBukti[i] != null) {
                                adaBarang = true;
                                System.out.println("Loker " + (i+1) + " -> Kasus: " + gudangBukti[i].getNomorKasus() + 
                                                   " | Barang: " + gudangBukti[i].getNamaBarang() + 
                                                   " | Kategori Safe: Level " + gudangBukti[i].hitungLevelKeamanan() +
                                                   " | Tipe Class: " + gudangBukti[i].getClass().getSimpleName());
                            }
                        }
                        if (!adaBarang) {
                            System.out.println("Gudang kosong steril. Belum ada barang bukti disita.");
                        }
                        break;

                    case 4:
                        System.out.println("\nMenonaktifkan enkripsi sistem logistik polri. Selesai.");
                        sistemAktif = false;
                        break;

                    default:
                        System.out.println("Pilihan menu salah! Gunakan angka 1-4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] Gangguan Akses! Sistem keamanan hanya menerima input angka.");
                input.nextLine(); // Reset buffer scanner
            }
        }
        input.close();
    }
}