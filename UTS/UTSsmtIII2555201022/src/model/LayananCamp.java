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
    private int stok;

    public LayananCamp(String kode, String namaLayanan, double hargaPerMalam, int stok) {
        this.kode = kode;
        this.namaLayanan = namaLayanan;
        setHargaPerMalam(hargaPerMalam);
        setStok(stok);
    }

    public String getKode() { return kode; }
    public String getNamaLayanan() { return namaLayanan; }
    public double getHargaPerMalam() { return hargaPerMalam; }
    public int getStok() { return stok; }

    public void setHargaPerMalam(double hargaPerMalam) {
        if (hargaPerMalam > 0) {
            this.hargaPerMalam = hargaPerMalam;
        } else {
            this.hargaPerMalam = 10000;
        }
    }

    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        } else {
            System.out.println("[Validasi] Stok tidak boleh negatif!");
        }
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah > 0 && this.stok >= jumlah) {
            this.stok -= jumlah;
            return true;
        }
        return false;
    }

    public static String buatSpasi(String teks, int panjang) {
        String hasil = teks;
        while (hasil.length() < panjang) {
            hasil = hasil + " ";
        }
        return hasil;
    }

    public abstract double hitungBiaya(int lamaMalam, int jumlahUnit, int jumlahOrang);
    public abstract void tampilkanDetail();
}
