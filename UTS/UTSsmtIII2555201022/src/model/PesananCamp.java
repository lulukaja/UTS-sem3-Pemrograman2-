/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LULUK
 */
import Interface.LayananBongkarPasang;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class PesananCamp {
    private String idPesanan;
    private String namaPenyewa;
    private String noIdentitas;
    private String noHpPenyewa;
    private LocalDate tglReservasi;
    private LocalDate tglCheckIn;
    private LocalDate tglCheckOut;
    private int lamaMalam;
    private ArrayList<LayananCamp> itemDipilih;
    private ArrayList<Integer> jumlahDipilih;
    private double totalBayar;

    public static final DateTimeFormatter FORMAT_TGL = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public PesananCamp(String idPesanan, String namaPenyewa, String noIdentitas, String noHpPenyewa, LocalDate tglCheckIn,
                       int lamaMalam, ArrayList<LayananCamp> itemDipilih, ArrayList<Integer> jumlahDipilih) {
        this.idPesanan = idPesanan;
        this.namaPenyewa = namaPenyewa;
        this.noIdentitas = noIdentitas;
        this.noHpPenyewa = noHpPenyewa;
        this.tglReservasi = LocalDate.now();
        this.tglCheckIn = tglCheckIn;
        this.lamaMalam = lamaMalam;
        this.tglCheckOut = tglCheckIn.plusDays(lamaMalam);
        this.itemDipilih = itemDipilih;
        this.jumlahDipilih = jumlahDipilih;
        this.totalBayar = hitungGrandTotal();
    }

    private double hitungGrandTotal() {
        double total = 0;
        for (int i = 0; i < itemDipilih.size(); i++) {
            total += itemDipilih.get(i).hitungBiaya(lamaMalam, jumlahDipilih.get(i));
        }
        return total;
    }

    public boolean isBentrokTanggal(LocalDate cariCheckIn, LocalDate cariCheckOut) {
        return this.tglCheckIn.isBefore(cariCheckOut) && this.tglCheckOut.isAfter(cariCheckIn);
    }

    public int getJumlahUnitDipesan(LayananCamp target) {
        int total = 0;
        for (int i = 0; i < itemDipilih.size(); i++) {
            if (itemDipilih.get(i).getKode().equals(target.getKode())) {
                total += jumlahDipilih.get(i);
            }
        }
        return total;
    }

    public LocalDate getTglCheckIn() { return tglCheckIn; }
    public LocalDate getTglCheckOut() { return tglCheckOut; }

    public void cetakNota() {
        System.out.println("\n======================================================================");
        System.out.println("                    NOTA RESERVASI PERALATAN CAMPING                  ");
        System.out.println("======================================================================");
        System.out.println("No. Nota : " + LayananCamp.buatSpasi(idPesanan, 24) + "Tgl Reservasi : " + KalenderHelper.getNamaHariIndo(tglReservasi) + ", " + tglReservasi.format(FORMAT_TGL));
        System.out.println("Penyewa  : " + LayananCamp.buatSpasi(namaPenyewa, 24) + "No. KTP/NIK   : " + noIdentitas);
        System.out.println("No. HP   : " + LayananCamp.buatSpasi(noHpPenyewa, 24) + "Durasi        : " + lamaMalam + " Malam");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("No.  Nama Layanan                  Qty      Durasi         Subtotal   ");
        System.out.println("----------------------------------------------------------------------");

        for (int i = 0; i < itemDipilih.size(); i++) {
            LayananCamp item = itemDipilih.get(i);
            int qty = jumlahDipilih.get(i);
            double subtotal = item.hitungBiaya(lamaMalam, qty);

            System.out.println(LayananCamp.buatSpasi((i + 1) + ".", 5) +
                               LayananCamp.buatSpasi(item.getNamaLayanan(), 30) +
                               LayananCamp.buatSpasi(qty + " unit", 9) +
                               LayananCamp.buatSpasi(lamaMalam + " malam", 15) +
                               "Rp " + (int) subtotal);

            if (item instanceof LayananBongkarPasang) {
                ((LayananBongkarPasang) item).jadwalBongkarPasang();
            }
        }

        System.out.println("----------------------------------------------------------------------");
        System.out.println(LayananCamp.buatSpasi("TOTAL PEMBAYARAN", 59) + "Rp " + (int) totalBayar);
        System.out.println("======================================================================");
        System.out.println("Jadwal Check-in  : " + KalenderHelper.getNamaHariIndo(tglCheckIn) + ", " + tglCheckIn.format(FORMAT_TGL) + " mulai pukul 14.00 WIB (Jam 2 Siang).");
        System.out.println("Jadwal Check-out : " + KalenderHelper.getNamaHariIndo(tglCheckOut) + ", " + tglCheckOut.format(FORMAT_TGL) + " maksimal pukul 12.00 WIB.");
        System.out.println("Info / No. Admin : 0812-3456-7890");
        System.out.println("======================================================================\n");
    }

    public void tampilkanRingkasanRiwayat() {
        System.out.println(idPesanan + " | " + namaPenyewa + " (" + noHpPenyewa + ") | " +
                           tglCheckIn.format(FORMAT_TGL) + " s.d. " + tglCheckOut.format(FORMAT_TGL) +
                           " (" + lamaMalam + " mlm) | Total: Rp " + (int) totalBayar);
    }
}