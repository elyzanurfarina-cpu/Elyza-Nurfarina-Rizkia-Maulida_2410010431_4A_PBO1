# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah aplikasi pengolahan dan manajemen logistik barang bukti kasus kriminalitas di lingkungan kepolisian (Police Evidence Management System) menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini menerima input berupa nomor Laporan Polisi (LP), deskripsi barang bukti, kategori barang, serta alokasi nomor loker di dalam gudang penyimpanan. Output yang dihasilkan berupa informasi detail mengenai lokasi penyimpanan, tingkat bahaya, serta standar operasional prosedur (SOP) penyegelan barang bukti tersebut secara otomatis.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, BarangBukti, BuktiUmum, BuktiBerbahaya, dan Main adalah contoh dari class.

```bash
public class BarangBukti {
    ...
}

public class BuktiBerbahaya extends BarangBukti {
    ...
}

public class BuktiUmum {
    ...
}

public class Main {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, gudangBukti[noLoker - 1] = buktiBaru; adalah contoh penyimpanan instance object yang dibuat lewat polimorfisme.

```bash
buktiBaru = new BuktiBerbahaya(namaBarang, 0);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, namaBarang dan nomorKasus adalah contoh atribut.

```bash
private String namaBarang;
private String nomorKasus;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object untuk mengisi nilai awal. Pada kode ini, constructor ada di dalam class BarangBukti dan diwariskan ke class anak.

```bash
public BarangBukti(String namaBarang, double nilaiEstimasiRupiah) {
    this.namaBarang = namaBarang;
    this.nilaiEstimasiRupiah = nilaiEstimasiRupiah;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut yang terproteksi. Pada kode ini, setIdSlotGudang dan setNomorKasus adalah contoh method mutator.

```bash
public void setNomorKasus(String nomorKasus) {
    this.nomorKasus = nomorKasus;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut yang di-private. Pada kode ini, getNamaBarang dan getNomorKasus adalah contoh method accessor.

```bash
public String getNamaBarang() {
    return namaBarang;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private/protected dan hanya bisa diakses aman melalui method.

```bash
private String namaBarang;
protected double nilaiEstimasiRupiah;
```

8. **Inheritance** adalah konsep di mana sebuah class anak (subclass) mewarisi property dan method dari class induk (superclass). Ditandai dengan sintaks extends.

```bash
public class BuktiBerbahaya extends BarangBukti {
    ...
}
```

9. **Polymorphism**(Overriding) adalah konsep di mana method di class anak memodifikasi atau menulis ulang fungsi milik class induk agar perilakunya spesifik (menggunakan anotasi @Override).

```bash
@Override
public int hitungLevelKeamanan() {
    return 3; // Mengubah level dasar menjadi level tertinggi untuk barang berbahaya
}
```

10. **Seleksi** adalah statement kontrol keputusan berdasarkan kondisi. Pada kode ini, menggunakan switch-case untuk menu utama dan if-else untuk penentuan jenis barang serta validasi ketersediaan loker array.

```bash
if (slotLokerTerisi[noLoker - 1] == false) {
    // Alokasikan loker kosong
} else {
    System.out.println("Maaf, Loker Sudah Terisi!");
}
```

11. **Perulangan** adalah statement kontrol untuk menjalankan blok kode berulang kali. Menggunakan loop while agar aplikasi terus aktif dan loop for untuk memetakan denah isi loker.

```bash
for (int i = 0; i < slotLokerTerisi.length; i++) {
    String status = slotLokerTerisi[i] ? "[TERISI]" : "[KOSONG]";
    System.out.println("Loker No. " + (i + 1) + " : " + status);
}
```

12. **Input Output Sederhana** menggunakan class Scanner untuk menerima ketikan dari petugas di keyboard dan method System.out.println untuk menampilkan output logistik.

```bash
Scanner input = new Scanner(System.in);
System.out.print("Masukkan Nama/Deskripsi Barang Bukti: ");
String namaBarang = input.nextLine();
```

13. **Array** adalah struktur data untuk menyimpan beberapa nilai dalam satu variabel tunggal. Proyek ini menggunakan array primitif untuk penanda status dan Array of Object untuk menampung objek barang bukti secara berkelompok.

```bash
boolean[] slotLokerTerisi = new boolean[5]; 
BarangBukti[] gudangBukti = new BarangBukti[5];
```

14. **Error Handling** menggunakan struktur try-catch (InputMismatchException) untuk mengisolasi error jika user salah menginputkan data huruf pada menu yang seharusnya diisi angka.

```bash
try {
    int menu = input.nextInt();
} catch (InputMismatchException e) {
    System.out.println("[ERROR] Gangguan Akses! Sistem keamanan hanya menerima input angka.");
    input.nextLine();
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Elyza Nurfarina Rizkia Maulida
NPM: 2410010431
