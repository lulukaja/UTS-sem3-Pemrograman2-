/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import Interface.LayananBongkarPasang;
import java.util.ArrayList;

/**
 *
 * @author LULUK
 */
public class PesananCamp {
     private String idPesanan;
    private String namaPenyewa;
    private String noIdentitas;
    private String hariCheckIn;
    private String tanggalCheckIn;
    private int lamaMalam;
    private int jumlahOrang;
    private ArrayList<LayananCamp> itemDipilih;
    private ArrayList<Integer> jumlahDipilih;
    private double totalBayar;

    public PesananCamp(String idPesanan, String namaPenyewa, String noIdentitas, String hariCheckIn, String tanggalCheckIn,
                       int lamaMalam, int jumlahOrang, ArrayList<LayananCamp> itemDipilih, ArrayList<Integer> jumlahDipilih) {
        this.idPesanan = idPesanan;
        this.namaPenyewa = namaPenyewa;
        this.noIdentitas = noIdentitas;
        this.hariCheckIn = hariCheckIn;
        this.tanggalCheckIn = tanggalCheckIn;
        this.lamaMalam = lamaMalam;
        this.jumlahOrang = jumlahOrang;
        this.itemDipilih = itemDipilih;
        this.jumlahDipilih = jumlahDipilih;
        this.totalBayar = hitungGrandTotal();
    }

    private double hitungGrandTotal() {
        double total = 0;
        for (int i = 0; i < itemDipilih.size(); i++) {
            total += itemDipilih.get(i).hitungBiaya(lamaMalam, jumlahDipilih.get(i), jumlahOrang);
        }
        return total;
    }

    public String getIdPesanan() { return idPesanan; }

    public void cetakNota() {
        boolean adaPaket = false;
        System.out.println("\n======================================================================");
        System.out.println("                    NOTA PENYEWAAN SINE CAMP OUTDOOR                  ");
        System.out.println("======================================================================");
        System.out.println("No. Nota : " + LayananCamp.buatSpasi(idPesanan, 25) + "Check-in : " + hariCheckIn + ", " + tanggalCheckIn);
        System.out.println("Penyewa  : " + LayananCamp.buatSpasi(namaPenyewa + " (" + noIdentitas + ")", 25) + "Durasi   : " + lamaMalam + " Malam (" + jumlahOrang + " Org)");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("No.  Nama Layanan                  Qty      Durasi         Subtotal   ");
        System.out.println("----------------------------------------------------------------------");

        for (int i = 0; i < itemDipilih.size(); i++) {
            LayananCamp item = itemDipilih.get(i);
            int qty = jumlahDipilih.get(i);
            double subtotal = item.hitungBiaya(lamaMalam, qty, jumlahOrang);

            String noRapi = LayananCamp.buatSpasi((i + 1) + ".", 5);
            String namaRapi = LayananCamp.buatSpasi(item.getNamaLayanan(), 30);
            String qtyRapi = LayananCamp.buatSpasi(qty + " unit", 9);
            String durasiRapi = LayananCamp.buatSpasi(lamaMalam + " malam", 15);

            System.out.println(noRapi + namaRapi + qtyRapi + durasiRapi + "Rp " + (int)subtotal);

            if (item instanceof LayananBongkarPasang) {
                ((LayananBongkarPasang) item).jadwalBongkarPasang();
                adaPaket = true;
            }
        }

        System.out.println("----------------------------------------------------------------------");
        System.out.println(LayananCamp.buatSpasi("TOTAL PEMBAYARAN", 59) + "Rp " + (int)totalBayar);
        System.out.println("======================================================================");
        System.out.println("Check-in: Maks 14.00 WIB | Check-out: Maks 12.00 WIB");
        if (!adaPaket) {
            System.out.println("*Catatan: Anda hanya menyewa item satuan.");
        }
        System.out.println("======================================================================\n");
    }

    // Tampilan ringkas di luar Riwayat Pemesanan (sesuai gambar + hari & tanggal)
    public void tampilkanRingkasanRiwayat() {
        System.out.println(idPesanan + " | " + namaPenyewa + " (ID: " + noIdentitas + ") | " + 
                           hariCheckIn + ", " + tanggalCheckIn + " (" + lamaMalam + " mlm, " + jumlahOrang + " org) | Total: Rp " + (int)totalBayar);
    }
}
