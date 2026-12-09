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
import Interface.LayananBongkarPasang;

public class PaketCamping extends LayananCamp implements LayananBongkarPasang {
    private int kapasitasOrang;
    private String fasilitas;

    public PaketCamping(String kode, String namaLayanan, double hargaPerMalam, int totalStokFisik, int kapasitasOrang, String fasilitas) {
        super(kode, namaLayanan, hargaPerMalam, totalStokFisik);
        this.kapasitasOrang = kapasitasOrang;
        this.fasilitas = fasilitas;
    }

    public int getKapasitasOrang() { return kapasitasOrang; }
    public String getFasilitas() { return fasilitas; }

    @Override
    public void jadwalBongkarPasang() {
        System.out.println("     -> [Info Paket] Muat " + kapasitasOrang + " orang | Sudah termasuk bongkar pasang.");
    }

    @Override
    public double hitungBiaya(int lamaMalam, int jumlahUnit) {
        double biayaPasang = 10000 * jumlahUnit;
        return (getHargaPerMalam() * jumlahUnit * lamaMalam) + biayaPasang;
    }
}