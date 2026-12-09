/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LULUK
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeSet;

public class SistemReservasi {
    private KatalogLayanan katalog = new KatalogLayanan();
    private ArrayList<PesananCamp> riwayatPesanan = new ArrayList<>();
    private int nomorUrutNota = 1;

    public void menuCekKatalog(Scanner input) {
        katalog.tampilkanKatalog(input, riwayatPesanan);
    }

    public void menuKelolaStok(Scanner input) {
        katalog.kelolaStokGudang(input);
    }

    public void menuBuatReservasi(Scanner input) {
        System.out.print("\nNama Penyewa        : ");
        String nama = input.nextLine();
        System.out.print("No. KTP/NIK         : ");
        String ktp = input.nextLine();
        System.out.print("No. HP Penyewa      : ");
        String noHp = input.nextLine();

        ArrayList<LayananCamp> itemDipilih = new ArrayList<>();
        ArrayList<Integer> jumlahDipilih = new ArrayList<>();

        prosesPilihKeranjang(input, itemDipilih, jumlahDipilih);
        if (itemDipilih.isEmpty()) {
            System.out.println("[Batal] Tidak ada layanan yang dipesan.");
            return;
        }

        LocalDate hariIni = LocalDate.now();
        tampilkanJadwalTerpakai(itemDipilih, jumlahDipilih, hariIni);
        prosesKonfirmasiTanggal(input, nama, ktp, noHp, itemDipilih, jumlahDipilih, hariIni);
    }

    private void prosesPilihKeranjang(Scanner input, ArrayList<LayananCamp> itemDipilih, ArrayList<Integer> jumlahDipilih) {
        ArrayList<LayananCamp> daftar = katalog.getDaftarLayanan();
        System.out.println("\n--- TAHAP 1: PILIH PAKET / ITEM SATUAN (Ketik 0 jika selesai) ---");
        while (true) {
            System.out.print("Pilih nomor layanan (1-" + daftar.size() + " atau 0 selesai): ");
            int nomor = input.nextInt();
            if (nomor == 0) break;

            int idx = nomor - 1;
            if (idx >= 0 && idx < daftar.size()) {
                LayananCamp layanan = daftar.get(idx);
                int sudahDiKeranjang = 0;
                for (int k = 0; k < itemDipilih.size(); k++) {
                    if (itemDipilih.get(k).getKode().equals(layanan.getKode())) sudahDiKeranjang += jumlahDipilih.get(k);
                }
                int maksUnit = layanan.getTotalStokFisik() - sudahDiKeranjang;

                if (maksUnit <= 0) {
                    System.out.println("   [Info] Maksimal aset fisik " + layanan.getNamaLayanan() + " sudah masuk keranjang semua.\n");
                    continue;
                }

                System.out.print("Berapa unit " + layanan.getNamaLayanan() + " (Maks aset: " + maksUnit + ")? ");
                int qty = input.nextInt();
                if (qty > 0 && qty <= maksUnit) {
                    itemDipilih.add(layanan);
                    jumlahDipilih.add(qty);
                    System.out.println("   [OK] " + layanan.getNamaLayanan() + " (" + qty + " unit) masuk keranjang.\n");
                } else {
                    System.out.println("   [Gagal] Jumlah tidak valid!\n");
                }
            } else {
                System.out.println("   [Error] Nomor tidak valid.\n");
            }
        }
        input.nextLine();
    }

    private void tampilkanJadwalTerpakai(ArrayList<LayananCamp> itemDipilih, ArrayList<Integer> jumlahDipilih, LocalDate hariIni) {
        System.out.println("\n--- INFO JADWAL TERPAKAI UNTUK PESANAN ANDA (Mulai Hari Ini: " + hariIni.format(PesananCamp.FORMAT_TGL) + ") ---");
        boolean adaJadwalTerpakai = false;
        TreeSet<LocalDate> tanggalPenuh = new TreeSet<>();

        for (int i = 0; i < itemDipilih.size(); i++) {
            LayananCamp cekItem = itemDipilih.get(i);
            int butuhQty = jumlahDipilih.get(i);
            boolean headerTampil = false;

            for (PesananCamp p : riwayatPesanan) {
                int qtyTerpakai = p.getJumlahUnitDipesan(cekItem);
                if (qtyTerpakai > 0 && p.getTglCheckOut().isAfter(hariIni)) {
                    adaJadwalTerpakai = true;
                    if (!headerTampil) {
                        System.out.println(" * " + cekItem.getNamaLayanan() + " (Anda pesan: " + butuhQty + " unit | Total gudang: " + cekItem.getTotalStokFisik() + " unit)");
                        headerTampil = true;
                    }

                    TreeSet<LocalDate> tglPesananIni = new TreeSet<>();
                    LocalDate mulai = p.getTglCheckIn().isBefore(hariIni) ? hariIni : p.getTglCheckIn();
                    for (LocalDate m = mulai; m.isBefore(p.getTglCheckOut()); m = m.plusDays(1)) {
                        tglPesananIni.add(m);
                        if (katalog.cekSisaStok(cekItem, m, m.plusDays(1), riwayatPesanan) < butuhQty) tanggalPenuh.add(m);
                    }

                    System.out.print("   - Terpakai " + qtyTerpakai + " unit -> ");
                    KalenderHelper.cetakDaftarTanggal(tglPesananIni, false);
                    int sisaRentang = katalog.cekSisaStok(cekItem, p.getTglCheckIn(), p.getTglCheckOut(), riwayatPesanan);
                    System.out.println(" -> Sisa stok tgl ini: " + sisaRentang + " unit");
                }
            }
        }

        if (!adaJadwalTerpakai) {
            System.out.println(" -> Semua barang yang Anda pilih FREE / KOSONG mulai hari ini ke depan!");
        } else if (tanggalPenuh.isEmpty()) {
            System.out.println("\n[Info] Meskipun ada jadwal terpakai di atas, sisa unit masih mencukupi pesanan Anda di semua tanggal!");
        } else {
            System.out.println("\n[!] Hindari Check-in / menginap pada tanggal berikut (Stok tidak cukup untuk pesanan Anda):");
            KalenderHelper.cetakDaftarTanggal(tanggalPenuh, true);
        }
        System.out.println("-".repeat(87));
    }

    private void prosesKonfirmasiTanggal(Scanner input, String nama, String ktp, String noHp,
                                         ArrayList<LayananCamp> itemDipilih, ArrayList<Integer> jumlahDipilih, LocalDate hariIni) {
        while (true) {
            System.out.print("Masukkan Tanggal Check-in (dd/MM/yyyy) atau ketik 'batal': ");
            String inputTgl = input.nextLine();
            if (inputTgl.equalsIgnoreCase("batal")) {
                System.out.println("[Batal] Reservasi dibatalkan.");
                return;
            }

            LocalDate tglIn = KalenderHelper.validasiTanggal(inputTgl);
            if (tglIn == null) {
                System.out.println("[Error] Tanggal tidak valid di kalender! Gunakan format dd/MM/yyyy.\n");
                continue;
            }
            if (tglIn.isBefore(hariIni)) {
                System.out.println("[Error] Tanggal Check-in tidak boleh tanggal yang sudah lewat (" + hariIni.format(PesananCamp.FORMAT_TGL) + ")!\n");
                continue;
            }

            System.out.print("Lama Menginap (malam) : ");
            int malam = input.nextInt();
            input.nextLine();
            if (malam <= 0) {
                System.out.println("[Error] Lama menginap minimal 1 malam!\n");
                continue;
            }

            LocalDate tglOut = tglIn.plusDays(malam);
            boolean semuaAman = true;
            for (int i = 0; i < itemDipilih.size(); i++) {
                LayananCamp cekItem = itemDipilih.get(i);
                int sisaTersedia = katalog.cekSisaStok(cekItem, tglIn, tglOut, riwayatPesanan);
                if (sisaTersedia < jumlahDipilih.get(i)) {
                    semuaAman = false;
                    System.out.println("   [!] BENTROK: " + cekItem.getNamaLayanan() + " tidak cukup di tanggal tersebut (Tersedia: " + sisaTersedia + " unit).");
                }
            }

            if (semuaAman) {
                String idNota = "CAMP-0" + nomorUrutNota++;
                PesananCamp pesananBaru = new PesananCamp(idNota, nama, ktp, noHp, tglIn, malam, itemDipilih, jumlahDipilih);
                riwayatPesanan.add(pesananBaru);
                System.out.println("\n[SUKSES] Reservasi berhasil dicatat!");
                pesananBaru.cetakNota();
                return;
            } else {
                System.out.println("   Silakan masukkan tanggal Check-in lain yang tidak bentrok dengan jadwal terpakai di atas.\n");
            }
        }
    }

    public void menuRiwayatNota(Scanner input) {
        if (riwayatPesanan.isEmpty()) {
            System.out.println("\n[Info] Belum ada jadwal reservasi.");
            return;
        }
        while (true) {
            System.out.println("\n" + "-".repeat(90));
            System.out.println("                       RIWAYAT & JADWAL PEMAKAIAN ALAT CAMPING                            ");
            System.out.println("-".repeat(90));
            for (int i = 0; i < riwayatPesanan.size(); i++) {
                System.out.print(LayananCamp.buatSpasi((i + 1) + ".", 4));
                riwayatPesanan.get(i).tampilkanRingkasanRiwayat();
            }
            System.out.println("-".repeat(90));
            System.out.print("Pilih nomor pesanan untuk cetak bukti nota (0 untuk kembali): ");
            int pilihRiwayat = input.nextInt();
            if (pilihRiwayat == 0) break;

            int idx = pilihRiwayat - 1;
            if (idx >= 0 && idx < riwayatPesanan.size()) {
                riwayatPesanan.get(idx).cetakNota();
            } else {
                System.out.println("[Error] Nomor pesanan tidak valid.");
            }
        }
    }
}