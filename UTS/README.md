# Sistem Reservasi & Penyewaan Paket Camping (Sine Camp Outdoor)

Aplikasi berbasis Java Console yang dikembangkan menggunakan **NetBeans IDE** untuk memenuhi tugas Ujian Tengah Semester (UTS) mata kuliah Pemrograman Berorientasi Objek (PBO). Aplikasi ini mengelola katalog paket camping, penyewaan item satuan, perhitungan biaya tambahan kapasitas tenda, pencetakan nota pemesanan, riwayat transaksi, serta pembaruan stok barang.

## Identitas Mahasiswa
- **Nama:** [Nama Lengkap Anda]
- **NIM:** [NIM Anda]
- **Kelas:** [Kelas Anda]
- **Link Video Presentasi (YouTube):** [Tempel Link Video YouTube Anda di Sini]

---

## Fitur Utama Program
1. **Cek Katalog Layanan:** Menampilkan daftar 6 Paket Camping (Standar hingga Platinum) lengkap dengan fasilitasnya serta 8 Item Satuan (Paket Grill, Kayu Bakar, Tikar, Kasur, Meja, Kursi, Tripod, Kipas Angin) beserta status stok terkini.
2. **Pemesanan Multi-Item & Nota Otomatis:** Pengguna dapat memasukkan data penyewa, memilih hari check-in (Senin–Minggu), tanggal check-in, lama menginap, dan memilih berbagai paket maupun item satuan sekaligus dalam satu transaksi hingga langsung tercetak nota pembayarannya.
3. **Riwayat Pemesanan & Cetak Ulang Bukti:** Menampilkan ringkasan seluruh transaksi yang masuk dan memungkinkan pengguna mencetak ulang bukti nota berdasarkan nomor pesanan.
4. **Manajemen Data Stok Barang:** Menampilkan sisa stok seluruh paket/item dan menyediakan fitur pembaruan stok dengan validasi input.

---

## Penerapan Konsep PBO dalam Proyek
1. **Class & Object:** Terdiri dari 5 class (`LayananCamp`, `PaketCamping`, `ItemSatuan`, `PesananCamp`, `MainApp`) dan 1 interface (`LayananBongkarPasang`) yang saling berinteraksi melalui instansiasi objek (`new`).
2. **Attribute & Method:** Menggunakan atribut spesifik pada tiap class serta method berparameter seperti `hitungBiaya(int lamaMalam, int jumlahUnit, int jumlahOrang)` dan `kurangiStok(int jumlah)`.
3. **Encapsulation:** Seluruh atribut menggunakan modifier `private` dengan akses melalui *getter* dan *setter* yang dilengkapi validasi pada `setStok()` dan `setHargaPerMalam()` untuk menolak nilai negatif.
4. **Inheritance:** Class `PaketCamping` dan `ItemSatuan` mewarisi atribut dan perilaku dasar dari superclass `LayananCamp` menggunakan kata kunci `extends`.
5. **Abstraction:** `LayananCamp` dideklarasikan sebagai `abstract class` yang memiliki dua *abstract method* (`hitungBiaya()` dan `tampilkanDetail()`) yang wajib diimplementasikan oleh subclass.
6. **Interface:** `LayananBongkarPasang` diimplementasikan oleh class `PaketCamping` menggunakan kata kunci `implements` untuk menampilkan informasi fasilitas bongkar pasang tenda pada nota.
7. **Polymorphism:**
   - **Method Overriding (`@Override`):** Perhitungan biaya pada `PaketCamping` otomatis menambahkan biaya Rp 15.000/orang/malam jika peserta melebihi kapasitas tenda, sedangkan `ItemSatuan` menghitung tarif lurus per unit.
   - **Runtime Polymorphism:** Menggunakan `ArrayList<LayananCamp>` sebagai referensi superclass yang menampung objek `PaketCamping` dan `ItemSatuan` secara bersamaan saat program berjalan.

---

## Class Diagram (UML)
![Class Diagram UML](nama-file-uml.png)

*(Catatan: Unggah gambar PNG hasil export dari Mermaid/FigJam ke repository GitHub Anda, lalu sesuaikan nama filenya pada tag gambar di atas).*

---

## Struktur Folder Proyek
```text
src/
├── interfaces/
│   └── LayananBongkarPasang.java
├── model/
│   ├── LayananCamp.java
│   ├── PaketCamping.java
│   ├── ItemSatuan.java
│   └── PesananCamp.java
└── main/
    └── MainApp.java
```

## Cara Menjalankan Program
1. Clone atau unduh repository ini ke komputer Anda.
2. Buka proyek menggunakan **NetBeans IDE** (atau IDE Java lainnya).
3. Pastikan struktur package (`interfaces`, `model`, `main`) sudah sesuai.
4. Buka file `src/main/MainApp.java`, lalu jalankan program dengan menekan **`Shift + F6`** (atau klik kanan -> **Run File**).
