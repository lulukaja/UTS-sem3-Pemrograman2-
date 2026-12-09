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

public class KatalogLayanan {
    private ArrayList<LayananCamp> daftarLayanan = new ArrayList<>();

    public KatalogLayanan() {
        daftarLayanan.add(new PaketCamping("PK01", "Paket Standar", 150000, 2, 2, "Tenda 2P, 2 Bantal, 1 Tikar, Bongkar Pasang"));
        daftarLayanan.add(new PaketCamping("PK02", "Paket Menengah", 230000, 2, 2, "Tenda 2P, Kasur, 2 Bantal, Tikar, Lampu, Kipas"));
        daftarLayanan.add(new PaketCamping("PK03", "Paket Premium", 280000, 2, 2, "Tenda 2P, Kasur, Meja Full Set, Kipas, Paket Grill"));
        daftarLayanan.add(new PaketCamping("PK04", "Paket Silver", 370000, 2, 4, "Tenda 4P, Kasur, 4 Bantal, 2 Tikar, Meja, Kipas"));
        daftarLayanan.add(new PaketCamping("PK05", "Paket Gold", 460000, 2, 4, "Tenda 4P, Kasur, 4 Bantal, Meja, Kipas, Paket Grill"));
        daftarLayanan.add(new PaketCamping("PK06", "Paket Platinum", 750000, 1, 8, "Tenda Dome 8P, 3 Kasur, 6 Bantal, 2 Meja, 6 Kursi, Grill"));

        daftarLayanan.add(new ItemSatuan("IT01", "Paket Grill & Isian", 100000, 4, "Set"));
        daftarLayanan.add(new ItemSatuan("IT02", "Tikar", 25000, 6, "Lembar"));
        daftarLayanan.add(new ItemSatuan("IT03", "Kasur", 40000, 5, "Unit"));
        daftarLayanan.add(new ItemSatuan("IT04", "Meja Lipat", 20000, 5, "Unit"));
        daftarLayanan.add(new ItemSatuan("IT05", "Kursi Lipat", 20000, 8, "Unit"));
        daftarLayanan.add(new ItemSatuan("IT06", "Tripod", 30000, 3, "Unit"));
        daftarLayanan.add(new ItemSatuan("IT07", "Oler & Kipas Angin", 50000, 4, "Set"));
    }

    public ArrayList<LayananCamp> getDaftarLayanan() { return daftarLayanan; }

    public int cekSisaStok(LayananCamp layanan, LocalDate in, LocalDate out, ArrayList<PesananCamp> riwayat) {
        int stokMin = layanan.getTotalStokFisik();
        for (LocalDate h = in; h.isBefore(out); h = h.plusDays(1)) {
            int terpakai = 0;
            for (PesananCamp p : riwayat) {
                if (p.isBentrokTanggal(h, h.plusDays(1))) {
                    terpakai += p.getJumlahUnitDipesan(layanan);
                }
            }
            stokMin = Math.min(stokMin, layanan.getTotalStokFisik() - terpakai);
        }
        return stokMin;
    }

    public String cariTanggalReady(LayananCamp layanan, LocalDate in, LocalDate out, ArrayList<PesananCamp> riwayat) {
        LocalDate terdekat = null;
        for (PesananCamp p : riwayat) {
            if (p.isBentrokTanggal(in, out) && p.getJumlahUnitDipesan(layanan) > 0) {
                if (terdekat == null || p.getTglCheckOut().isBefore(terdekat)) terdekat = p.getTglCheckOut();
            }
        }
        return (terdekat != null) ? terdekat.format(PesananCamp.FORMAT_TGL) : "Segera";
    }

    public void tampilkanKatalog(Scanner input, ArrayList<PesananCamp> riwayat) {
        System.out.print("\nMasukkan Tanggal Check-in (dd/MM/yyyy) : ");
        LocalDate cekIn = KalenderHelper.validasiTanggal(input.nextLine());
        if (cekIn == null) {
            System.out.println("[Error] Tanggal tidak valid! Gunakan format dd/MM/yyyy (contoh: 12/12/2026).");
            return;
        }

        System.out.print("Rencana Lama Sewa (malam)              : ");
        int jumlahMalam = input.nextInt();
        input.nextLine();
        if (jumlahMalam <= 0) {
            System.out.println("[Error] Lama sewa minimal 1 malam!");
            return;
        }

        LocalDate cekOut = cekIn.plusDays(jumlahMalam);
        System.out.println("\n" + "-".repeat(86));
        System.out.println(" KATALOG & STOK TERSEDIA (" + jumlahMalam + " Malam)");
        System.out.println(" Jadwal : " + KalenderHelper.getNamaHariIndo(cekIn) + ", " + cekIn.format(PesananCamp.FORMAT_TGL)
                + " s.d. " + KalenderHelper.getNamaHariIndo(cekOut) + ", " + cekOut.format(PesananCamp.FORMAT_TGL));
        System.out.println("-".repeat(86));

        boolean judulPaket = false, judulSatuan = false;
        for (int i = 0; i < daftarLayanan.size(); i++) {
            LayananCamp l = daftarLayanan.get(i);
            int sisa = cekSisaStok(l, cekIn, cekOut, riwayat);
            String status = (sisa > 0) ? "Tersedia: " + sisa + " unit"
                    : "KOSONG! (Ready kembali tgl: " + cariTanggalReady(l, cekIn, cekOut, riwayat) + ")";

            if (l instanceof PaketCamping && !judulPaket) {
                System.out.println("--- PAKET CAMPING ---");
                judulPaket = true;
            } else if (l instanceof ItemSatuan && !judulSatuan) {
                System.out.println("\n--- ITEM SATUAN ---");
                judulSatuan = true;
            }

            String labelHarga = (l instanceof ItemSatuan)
                    ? "Rp " + (int) l.getHargaPerMalam() + "/" + ((ItemSatuan) l).getSatuan() + "/mlm"
                    : "Rp " + (int) l.getHargaPerMalam() + "/mlm";

            System.out.println(LayananCamp.buatSpasi((i + 1) + ".", 4) + LayananCamp.buatSpasi(l.getNamaLayanan(), 24)
                    + "| " + LayananCamp.buatSpasi(labelHarga, 20) + "| " + status);

            if (l instanceof PaketCamping) {
                PaketCamping pk = (PaketCamping) l;
                System.out.println("    Muat " + pk.getKapasitasOrang() + " orang | Isi: " + pk.getFasilitas());
            }

            if (sisa < l.getTotalStokFisik()) {
                for (LocalDate h = cekIn; h.isBefore(cekOut); h = h.plusDays(1)) {
                    int sisaHarian = cekSisaStok(l, h, h.plusDays(1), riwayat);
                    System.out.println("    -> " + KalenderHelper.getNamaHariIndo(h) + ", " + h.format(PesananCamp.FORMAT_TGL) + " : Sisa " + sisaHarian + " unit");
                }
            }
        }
        System.out.println("-".repeat(86));
    }

    public void kelolaStokGudang(Scanner input) {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("                    DATA TOTAL STOK FISIK GUDANG                      ");
        System.out.println("-".repeat(70));
        for (int i = 0; i < daftarLayanan.size(); i++) {
            LayananCamp item = daftarLayanan.get(i);
            System.out.println(LayananCamp.buatSpasi((i + 1) + ".", 5)
                    + LayananCamp.buatSpasi("[" + item.getKode() + "]", 7)
                    + LayananCamp.buatSpasi(item.getNamaLayanan(), 30) + item.getTotalStokFisik() + " unit");
        }
        System.out.println("-".repeat(70));
        System.out.print("Ingin ubah total aset fisik gudang? (1 = Ya, 0 = Kembali): ");
        if (input.nextInt() == 1) {
            System.out.print("Pilih nomor barang (1-" + daftarLayanan.size() + "): ");
            int idxBarang = input.nextInt() - 1;
            if (idxBarang >= 0 && idxBarang < daftarLayanan.size()) {
                LayananCamp barang = daftarLayanan.get(idxBarang);
                System.out.print("Masukkan jumlah total unit fisik baru: ");
                barang.setTotalStokFisik(input.nextInt());
                System.out.println("[Info] Total fisik " + barang.getNamaLayanan() + " sekarang: " + barang.getTotalStokFisik() + " unit.");
            }
        }
    }
}