/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

/**
 *
 * @author LULUK
 */
import java.util.Scanner;
import model.SistemReservasi;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        SistemReservasi sistem = new SistemReservasi();
        int pilihan;

        do {
            System.out.println("\n=== SISTEM RESERVASI & PENYEWAAN CAMPING ===");
            System.out.println("1. Cek Katalog & Ketersediaan Stok (Input Tanggal)");
            System.out.println("2. Buat Reservasi / Pemesanan");
            System.out.println("3. Riwayat & Cetak Bukti Nota");
            System.out.println("4. Kelola Total Stok Fisik Gudang");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1: sistem.menuCekKatalog(input); break;
                case 2: sistem.menuBuatReservasi(input); break;
                case 3: sistem.menuRiwayatNota(input); break;
                case 4: sistem.menuKelolaStok(input); break;
                case 0: System.out.println("Program selesai."); break;
                default: System.out.println("Menu tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }
}