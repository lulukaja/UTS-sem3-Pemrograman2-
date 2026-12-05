/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LULUK
 */
public class ItemSatuan extends LayananCamp{
     private String satuan;

    public ItemSatuan(String kode, String namaLayanan, double hargaPerMalam, int stok, String satuan) {
        super(kode, namaLayanan, hargaPerMalam, stok);
        this.satuan = satuan;
    }

    @Override
    public double hitungBiaya(int lamaMalam, int jumlahUnit, int jumlahOrang) {
        return getHargaPerMalam() * jumlahUnit * lamaMalam;
    }

    @Override
    public void tampilkanDetail() {
        String namaRapi = buatSpasi(getNamaLayanan() + " (Per " + satuan + ")", 30);
        String hargaRapi = buatSpasi("Rp " + (int)getHargaPerMalam() + "/mlm", 15);
        System.out.println("[SATUAN] " + namaRapi + "| " + hargaRapi + "| Stok: " + getStok());
    }
}
