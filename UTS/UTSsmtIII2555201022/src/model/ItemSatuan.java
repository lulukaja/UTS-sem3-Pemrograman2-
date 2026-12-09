/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LULUK
 */
public class ItemSatuan extends LayananCamp {
    private String satuan;

    public ItemSatuan(String kode, String namaLayanan, double hargaPerMalam, int totalStokFisik, String satuan) {
        super(kode, namaLayanan, hargaPerMalam, totalStokFisik);
        this.satuan = satuan;
    }

    public String getSatuan() { return satuan; }

    @Override
    public double hitungBiaya(int lamaMalam, int jumlahUnit) {
        return getHargaPerMalam() * jumlahUnit * lamaMalam;
    }
}