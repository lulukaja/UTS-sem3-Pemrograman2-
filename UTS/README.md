# Sistem Reservasi & Penyewaan Peralatan Camping

Aplikasi berbasis konsol (CLI) yang dibangun menggunakan bahasa pemrograman Java untuk memenuhi tugas Ujian Tengah Semester (UTS) mata kuliah Pemrograman 2 tentang (Pemrograman Berorientasi Objek).

## Deskripsi Aplikasi
**Sistem Reservasi & Penyewaan Peralatan Camping** merupakan aplikasi manajemen penyewaan perlengkapan *outdoor* yang membantu pengelola maupun penyewa dalam mengatur jadwal, stok gudang, dan transaksi penyewaan:
1. **Paket Camping:** Menyediakan berbagai pilihan paket lengkap (tenda, kasur, bantal, tikar, hingga perlengkapan *grill*) yang sudah mencakup layanan bongkar pasang.
2. **Item Satuan & Cek Bentrok Jadwal:** Menyediakan penyewaan perlengkapan secara satuan per malam yang dilengkapi pengecekan ketersediaan stok harian berdasarkan tanggal *check-in* dan *check-out* agar tidak terjadi pemesanan ganda (*double booking*).
3. **Pengelolaan Stok Gudang & Nota Otomatis:** Mendukung pembaruan total aset fisik di gudang serta penerbitan bukti nota lengkap dengan rincian biaya dan aturan jam operasional (*check-in* mulai pukul 14.00 WIB dan *check-out* maksimal pukul 12.00 WIB).

> **Catatan:** Data katalog paket, harga sewa, dan jumlah stok fisik gudang di dalam aplikasi ini merupakan simulasi untuk keperluan akademik mata kuliah Pemrograman Berorientasi Objek.

---

## Fitur Utama
1. **Cek Katalog & Ketersediaan Stok (Input Tanggal):** Menampilkan daftar paket camping dan item satuan beserta harga per malam, kapasitas, fasilitas, rincian sisa stok harian pada rentang tanggal sewa, serta informasi tanggal *ready* terdekat jika stok habis.
2. **Buat Reservasi / Pemesanan:** Memilih beberapa paket maupun item satuan dalam satu keranjang, menampilkan kalender jadwal barang yang sedang terpakai, memberi peringatan tanggal yang tidak mencukupi stok, serta memvalidasi tanggal *check-in* sebelum menerbitkan nota reservasi.
3. **Riwayat & Cetak Bukti Nota:** Menampilkan daftar seluruh transaksi reservasi yang tercatat dan mencetak ulang bukti nota lengkap dengan jadwal *check-in* (14.00 WIB), *check-out* (12.00 WIB), serta keterangan layanan bongkar pasang.
4. **Kelola Total Stok Fisik Gudang:** Menampilkan total aset fisik setiap barang di gudang dan memungkinkan pembaruan jumlah unit dengan validasi agar stok tidak bernilai negatif.

---

## Struktur Package
```text
src/
├── Interface/
│   └── LayananBongkarPasang.java   (Interface)
├── model/
│   ├── LayananCamp.java            (Abstract Class / Superclass)
│   ├── ItemSatuan.java             (Subclass 1)
│   ├── PaketCamping.java           (Subclass 2 & Implements Interface)
│   ├── PesananCamp.java            (Class Transaksi & Cetak Nota)
│   ├── KatalogLayanan.java         (Pengelola Katalog & Stok Harian)
│   ├── SistemReservasi.java        (Pengelola Alur Reservasi & Riwayat)
│   └── KalenderHelper.java         (Utility Validasi & Format Tanggal)
└── Main/
    └── Main.java                   (Menu utama & interaksi konsol)
```

---

## Penerapan Konsep PBO (OOP)
1. **Class & Object:** Program dibangun dari 8 *class* yang saling berelasi (`LayananCamp`, `ItemSatuan`, `PaketCamping`, `PesananCamp`, `KatalogLayanan`, `SistemReservasi`, `KalenderHelper`, dan `Main`).
2. **Attribute & Method:** Setiap *class* memiliki atribut data dan *method* berparameter untuk memproses logika program, seperti `hitungBiaya(int lamaMalam, int jumlahUnit)` dan `isBentrokTanggal(LocalDate cariCheckIn, LocalDate cariCheckOut)`.
3. **Encapsulation:** Seluruh atribut dideklarasikan menggunakan modifier `private` dan diakses melalui *getter* serta *setter* yang dilengkapi validasi pada `LayananCamp` (`setHargaPerMalam` dan `setTotalStokFisik`).
4. **Inheritance:** `ItemSatuan` dan `PaketCamping` mewarisi atribut dan *method* dari *superclass* `LayananCamp` menggunakan kata kunci `extends`.
5. **Abstraction:** `LayananCamp` dideklarasikan sebagai `abstract class` yang memiliki *abstract method* `hitungBiaya(int lamaMalam, int jumlahUnit)` untuk diimplementasikan oleh kelas turunannya.
6. **Interface:** `LayananBongkarPasang` mendefinisikan kontrak *method* `jadwalBongkarPasang()` yang diimplementasikan (`implements`) oleh `PaketCamping`.
7. **Polymorphism:**
   * **Method Overriding:** *Method* `hitungBiaya(...)` di-*override* dengan perhitungan berbeda antara `ItemSatuan` (harga sewa murni) dan `PaketCamping` (ditambah biaya bongkar pasang Rp 10.000 per unit).
   * **Reference Superclass:** Koleksi `ArrayList<LayananCamp>` digunakan untuk menampung objek `PaketCamping` dan `ItemSatuan` secara bersamaan, di mana pemanggilan `hitungBiaya(...)` menyesuaikan objek aslinya saat program berjalan (*runtime*).

---

## Alur Penggunaan & Input Program

### Menu Utama
Saat program dijalankan, pengguna memilih nomor menu menggunakan angka `0` sampai `4`:
```text
=== SISTEM RESERVASI & PENYEWAAN CAMPING ===
1. Cek Katalog & Ketersediaan Stok (Input Tanggal)
2. Buat Reservasi / Pemesanan
3. Riwayat & Cetak Bukti Nota
4. Kelola Total Stok Fisik Gudang
0. Keluar
Pilih menu:
```

### Penjelasan Input Setiap Menu
1. **Menu 1 — Cek Katalog & Ketersediaan Stok:**
   * **Input:** Tanggal *check-in* dengan format `dd/MM/yyyy` (contoh: `12/12/2026`) dan rencana lama sewa dalam satuan malam (minimal `1`).
   * **Output:** Menampilkan daftar seluruh Paket Camping dan Item Satuan beserta harga per malam, spesifikasi fasilitas, serta sisa unit yang tersedia pada rentang tanggal tersebut (termasuk tanggal *ready* terdekat jika stok kosong).
2. **Menu 2 — Buat Reservasi / Pemesanan (Terdiri dari 3 Tahap):**
   * **Data Penyewa:** Input nama penyewa, nomor KTP/NIK, dan nomor HP penyewa.
   * **Tahap 1 (Pilih Layanan ke Keranjang):** Input nomor urut layanan (`1`–`13`) dan jumlah unit yang ingin disewa (bisa memilih lebih dari satu jenis layanan). Ketik `0` jika selesai memilih.
   * **Tahap 2 (Info Jadwal Terpakai):** Sistem otomatis menampilkan riwayat tanggal yang sudah terpakai untuk barang yang dipilih serta daftar tanggal yang harus dihindari karena stok tidak mencukupi.
   * **Tahap 3 (Konfirmasi Tanggal & Cetak Nota):** Input tanggal *check-in* (`dd/MM/yyyy`) yang tidak bentrok (atau ketik `batal` untuk membatalkan) dan lama menginap (malam). Jika stok aman, sistem menyimpan pesanan dan langsung mencetak bukti nota.
3. **Menu 3 — Riwayat & Cetak Bukti Nota:**
   * **Output & Input:** Menampilkan daftar seluruh pesanan yang pernah dibuat. Pengguna dapat menginput nomor urut pesanan untuk mencetak ulang bukti nota lengkap, atau ketik `0` untuk kembali ke menu utama.
4. **Menu 4 — Kelola Total Stok Fisik Gudang:**
   * **Output & Input:** Menampilkan daftar seluruh barang beserta total aset fisik di gudang. Pengguna dapat memilih `1` (Ya) untuk memperbarui stok dengan memilih nomor barang (`1`–`13`) dan memasukkan jumlah total unit baru (`>= 0`), atau ketik `0` untuk kembali ke menu utama.
0. **Menu 0 — Keluar:**
   * Menghentikan program dan menutup sesi aplikasi.

### Contoh Output Nota Reservasi
```text
======================================================================
                    NOTA RESERVASI PERALATAN CAMPING                  
======================================================================
No. Nota : CAMP-01                 Tgl Reservasi : Selasa, 08/12/2026
Penyewa  : Budi Santoso            No. KTP/NIK   : 3505123456780001
No. HP   : 081234567890            Durasi        : 2 Malam
----------------------------------------------------------------------
No.  Nama Layanan                  Qty      Durasi         Subtotal   
----------------------------------------------------------------------
1.   Paket Standar                 1 unit   2 malam        Rp 310000
     -> [Info Paket] Muat 2 orang | Sudah termasuk bongkar pasang.
2.   Kursi Lipat                   2 unit   2 malam        Rp 80000
----------------------------------------------------------------------
TOTAL PEMBAYARAN                                           Rp 390000
======================================================================
Jadwal Check-in  : Sabtu, 12/12/2026 mulai pukul 14.00 WIB (Jam 2 Siang).
Jadwal Check-out : Senin, 14/12/2026 maksimal pukul 12.00 WIB.
Info / No. Admin : 0812-3456-7890
======================================================================
```