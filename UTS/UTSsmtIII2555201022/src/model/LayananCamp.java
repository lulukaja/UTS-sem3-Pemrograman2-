/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author LULUK
 */
public abstract class LayananCamp {
    private String kode;
    private String namaLayanan;
    private double hargaPerMalam;
    private int totalStokFisik;

    public LayananCamp(String kode, String namaLayanan, double hargaPerMalam, int totalStokFisik) {
        this.kode = kode;
        this.namaLayanan = namaLayanan;
        setHargaPerMalam(hargaPerMalam);
        setTotalStokFisik(totalStokFisik);
    }

    public String getKode() { return kode; }
    public String getNamaLayanan() { return namaLayanan; }
    public double getHargaPerMalam() { return hargaPerMalam; }
    public int getTotalStokFisik() { return totalStokFisik; }

    public void setHargaPerMalam(double hargaPerMalam) {
        this.hargaPerMalam = (hargaPerMalam > 0) ? hargaPerMalam : 10000;
    }

    public void setTotalStokFisik(int totalStokFisik) {
        if (totalStokFisik >= 0) {
            this.totalStokFisik = totalStokFisik;
        } else {
            System.out.println("[Validasi] Stok fisik tidak boleh negatif!");
        }
    }

    public static String buatSpasi(String teks, int panjang) {
        return String.format("%-" + panjang + "s", teks);
    }

    public abstract double hitungBiaya(int lamaMalam, int jumlahUnit);
}