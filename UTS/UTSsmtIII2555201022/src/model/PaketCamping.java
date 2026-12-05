/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import Interface.LayananBongkarPasang;
/**
 *
 * @author LULUK
 */
public class PaketCamping extends LayananCamp implements LayananBongkarPasang{
    private int kapasitasOrang;
    private String fasilitas;

    public PaketCamping(String kode, String namaLayanan, double hargaPerMalam, int stok, int kapasitasOrang, String fasilitas) {
        super(kode, namaLayanan, hargaPerMalam, stok);
        this.kapasitasOrang = kapasitasOrang;
        this.fasilitas = fasilitas;
    }

    @Override
    public void jadwalBongkarPasang() {
        System.out.println("     -> [Fasilitas Paket] Termasuk layanan bongkar pasang tenda oleh kru basecamp.");
    }

    @Override
    public double hitungBiaya(int lamaMalam, int jumlahUnit, int jumlahOrang) {
        double biayaDasar = getHargaPerMalam() * jumlahUnit * lamaMalam;
        int totalKapasitas = kapasitasOrang * jumlahUnit;
        int kelebihanOrang = jumlahOrang - totalKapasitas;
        double biayaTambahanOrang = 0;
        
        if (kelebihanOrang > 0) {
            biayaTambahanOrang = kelebihanOrang * 15000 * lamaMalam;
        }
        
        return biayaDasar + biayaTambahanOrang;
    }

    @Override
    public void tampilkanDetail() {
        String namaRapi = buatSpasi(getNamaLayanan() + " (Maks " + kapasitasOrang + " Org)", 30);
        String hargaRapi = buatSpasi("Rp " + (int)getHargaPerMalam() + "/mlm", 15);
        System.out.println("[PAKET]  " + namaRapi + "| " + hargaRapi + "| Stok: " + getStok());
        System.out.println("             Isi: " + fasilitas);
    }
}
