/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import java.util.ArrayList;
import java.util.Scanner;
import model.*;
import Interface.LayananBongkarPasang;

/**
 *
 * @author LULUK
 */
public class Main {
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);

        ArrayList<LayananCamp> daftarLayanan = new ArrayList<>();

        // 1. Daftar 6 Paket Camping
        daftarLayanan.add(new PaketCamping("PK01", "Paket Standar", 150000, 5, 2, "Tenda 2P, 2 Bantal, 1 Tikar, Bongkar Pasang"));
        daftarLayanan.add(new PaketCamping("PK02", "Paket Menengah", 230000, 4, 2, "Tenda 2P, Kasur, 2 Bantal, Tikar, Lampu, Kipas"));
        daftarLayanan.add(new PaketCamping("PK03", "Paket Premium", 280000, 4, 2, "Tenda 2P, Kasur, Meja Full Set, Kipas, Paket Grill"));
        daftarLayanan.add(new PaketCamping("PK04", "Paket Silver", 370000, 3, 4, "Tenda 4P, Kasur, 4 Bantal, 2 Tikar, Meja, Kipas"));
        daftarLayanan.add(new PaketCamping("PK05", "Paket Gold", 460000, 3, 4, "Tenda 4P, Kasur, 4 Bantal, Meja, Kipas, Paket Grill"));
        daftarLayanan.add(new PaketCamping("PK06", "Paket Platinum", 750000, 2, 8, "Tenda Dome 8P, 3 Kasur, 6 Bantal, 2 Meja, 6 Kursi, Grill"));

        // 2. Daftar 8 Sewa Per Item / Satuan
        daftarLayanan.add(new ItemSatuan("IT01", "Paket Grill & Isian", 100000, 6, "Set"));
        daftarLayanan.add(new ItemSatuan("IT02", "Kayu Bakar", 30000, 15, "Ikat"));
        daftarLayanan.add(new ItemSatuan("IT03", "Tikar", 25000, 10, "Lembar"));
        daftarLayanan.add(new ItemSatuan("IT04", "Kasur", 40000, 8, "Unit"));
        daftarLayanan.add(new ItemSatuan("IT05", "Meja Lipat", 20000, 8, "Unit"));
        daftarLayanan.add(new ItemSatuan("IT06", "Kursi Lipat", 20000, 12, "Unit"));
        daftarLayanan.add(new ItemSatuan("IT07", "Tripod", 30000, 5, "Unit"));
        daftarLayanan.add(new ItemSatuan("IT08", "Oler & Kipas Angin", 50000, 6, "Set"));

        ArrayList<PesananCamp> riwayatPesanan = new ArrayList<>();
        String[] daftarHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu", "Minggu"};
        int nomorUrutNota = 1;
        int pilihan;

        do {
            System.out.println("\n=== SINE CAMP OUTDOOR - SISTEM RESERVASI ===");
            System.out.println("1. Cek Katalog");
            System.out.println("2. Pemesanan");
            System.out.println("3. Riwayat Pemesanan");
            System.out.println("4. Data Stok Barang");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.println("\n----------------------------------------------------------------------");
                    System.out.println("                KATALOG PAKET & ITEM SATUAN CAMPING                   ");
                    System.out.println("----------------------------------------------------------------------");
                    for (int i = 0; i < daftarLayanan.size(); i++) {
                        String noRapi = LayananCamp.buatSpasi((i + 1) + ".", 4);
                        System.out.print(noRapi);
                        daftarLayanan.get(i).tampilkanDetail();
                    }
                    System.out.println("----------------------------------------------------------------------");
                    System.out.println("*Note: Melebihi kapasitas tenda kena tambahan Rp 15.000/orang/malam.");
                    break;

                case 2:
                    System.out.print("\nNama Penyewa              : ");
                    String nama = input.nextLine();
                    System.out.print("No. KTP/SIM (Jaminan)     : ");
                    String ktp = input.nextLine();

                    System.out.println("Pilih Hari Check-in:");
                    for (int i = 0; i < daftarHari.length; i++) {
                        System.out.print((i + 1) + "." + daftarHari[i] + "  ");
                    }
                    System.out.print("\nMasukkan nomor hari (1-7) : ");
                    int pilihHari = input.nextInt();
                    input.nextLine();
                    String hariTerpilih = (pilihHari >= 1 && pilihHari <= 7) ? daftarHari[pilihHari - 1] : "Senin";

                    System.out.print("Tanggal Check-in (dd/mm/yyyy): ");
                    String tanggal = input.nextLine();

                    System.out.print("Lama Menginap (malam)     : ");
                    int malam = input.nextInt();
                    System.out.print("Total Peserta (orang)     : ");
                    int orang = input.nextInt();

                    ArrayList<LayananCamp> itemDipilih = new ArrayList<>();
                    ArrayList<Integer> jumlahDipilih = new ArrayList<>();

                    System.out.println("\n--- PILIH PAKET / ITEM SATUAN (Ketik 0 jika selesai) ---");
                    while (true) {
                        System.out.print("Pilih nomor layanan (1-" + daftarLayanan.size() + " atau 0 selesai): ");
                        int nomor = input.nextInt();

                        if (nomor == 0) {
                            break;
                        }

                        int idx = nomor - 1;
                        if (idx >= 0 && idx < daftarLayanan.size()) {
                            LayananCamp layanan = daftarLayanan.get(idx);
                            System.out.print("Berapa unit " + layanan.getNamaLayanan() + " (Stok: " + layanan.getStok() + ")? ");
                            int qty = input.nextInt();

                            if (layanan.kurangiStok(qty)) {
                                itemDipilih.add(layanan);
                                jumlahDipilih.add(qty);
                                System.out.println("   [OK] " + layanan.getNamaLayanan() + " (" + qty + " unit) masuk pesanan.\n");
                            } else {
                                System.out.println("   [Gagal] Stok tidak mencukupi!\n");
                            }
                        } else {
                            System.out.println("   [Error] Nomor tidak valid.\n");
                        }
                    }

                    if (!itemDipilih.isEmpty()) {
                        String idNota = "CAMP-0" + nomorUrutNota++;
                        PesananCamp pesananBaru = new PesananCamp(idNota, nama, ktp, hariTerpilih, tanggal, malam, orang, itemDipilih, jumlahDipilih);
                        riwayatPesanan.add(pesananBaru);
                        System.out.println("\n[Berhasil] Pesanan disimpan dengan No. Nota: " + idNota);
                        pesananBaru.cetakNota(); // Langsung cetak nota setelah pemesanan
                    } else {
                        System.out.println("[Batal] Tidak ada layanan yang dipilih.");
                    }
                    break;

                case 3:
                    if (riwayatPesanan.isEmpty()) {
                        System.out.println("\n[Info] Belum ada riwayat pemesanan.");
                        break;
                    }
                    while (true) {
                        System.out.println("\n------------------------------------------------------------------------------------------");
                        System.out.println("                                 RIWAYAT PEMESANAN CAMPING                                ");
                        System.out.println("------------------------------------------------------------------------------------------");
                        for (int i = 0; i < riwayatPesanan.size(); i++) {
                            String noRapi = LayananCamp.buatSpasi((i + 1) + ".", 4);
                            System.out.print(noRapi);
                            riwayatPesanan.get(i).tampilkanRingkasanRiwayat();
                        }
                        System.out.println("------------------------------------------------------------------------------------------");
                        System.out.print("Pilih nomor pesanan untuk lihat/cetak bukti nota (0 untuk kembali): ");
                        int pilihRiwayat = input.nextInt();

                        if (pilihRiwayat == 0) {
                            break;
                        }

                        int idxRiwayat = pilihRiwayat - 1;
                        if (idxRiwayat >= 0 && idxRiwayat < riwayatPesanan.size()) {
                            riwayatPesanan.get(idxRiwayat).cetakNota();
                        } else {
                            System.out.println("[Error] Nomor pesanan tidak valid.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n----------------------------------------------------------------------");
                    System.out.println("                      DATA STOK BARANG & PAKET                        ");
                    System.out.println("----------------------------------------------------------------------");
                    System.out.println("No.  Kode   Nama Layanan & Paket          Sisa Stok                   ");
                    System.out.println("----------------------------------------------------------------------");
                    for (int i = 0; i < daftarLayanan.size(); i++) {
                        LayananCamp item = daftarLayanan.get(i);
                        String noRapi = LayananCamp.buatSpasi((i + 1) + ".", 5);
                        String kodeRapi = LayananCamp.buatSpasi("[" + item.getKode() + "]", 7);
                        String namaRapi = LayananCamp.buatSpasi(item.getNamaLayanan(), 30);
                        System.out.println(noRapi + kodeRapi + namaRapi + item.getStok() + " unit");
                    }
                    System.out.println("----------------------------------------------------------------------");
                    System.out.print("Ingin ubah stok barang? (1 = Ya, 0 = Kembali): ");
                    int aksiStok = input.nextInt();
                    if (aksiStok == 1) {
                        System.out.print("Pilih nomor barang (1-" + daftarLayanan.size() + "): ");
                        int idxBarang = input.nextInt() - 1;
                        if (idxBarang >= 0 && idxBarang < daftarLayanan.size()) {
                            LayananCamp barang = daftarLayanan.get(idxBarang);
                            System.out.print("Masukkan jumlah stok baru (atau coba input minus untuk uji validasi): ");
                            int stokBaru = input.nextInt();
                            barang.setStok(stokBaru);
                            System.out.println("[Info] Stok " + barang.getNamaLayanan() + " saat ini: " + barang.getStok() + " unit.");
                                }
                            }
                            break;
                    case 0:
                        System.out.println("Terima kasih telah menggunakan sistem Sine Camp Outdoor.");
                        break;
                    default:
                        System.out.println("Menu tidak valid.");
                            }
                        } while (pilihan != 0);
                        input.close();
                    }
}