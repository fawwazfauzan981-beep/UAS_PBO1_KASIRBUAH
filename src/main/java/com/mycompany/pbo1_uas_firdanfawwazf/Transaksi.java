/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo1_uas_firdanfawwazf;

/**
 *
 * @author LENOVO
 */
import java.util.ArrayList;
import java.util.List;

// CLASS RELASI
// Transaksi memiliki banyak Buah (AGGREGATION)
// Mengimplementasikan interface CetakStruk
public class Transaksi implements CetakStruk {
    private Integer idTransaksi;
    private String tanggal;

    // RELASI: satu transaksi menyimpan banyak item buah
    private ArrayList<ItemTransaksi> daftarItem;

    private Double totalHarga;

    public Transaksi(Integer idTransaksi, String tanggal) {
        this.idTransaksi = idTransaksi;
        this.tanggal = tanggal;
        daftarItem = new ArrayList<>();
        totalHarga = 0.0;
    }

    // POLYMORPHISM
    // Parameter bertipe superclass Buah
   public void tambahBuah(Buah buah, Double berat) {
    ItemTransaksi item = new ItemTransaksi(buah, berat);
    daftarItem.add(item);
    hitungUlangTotal();
    }
   // Digunakan setelah ubah data
    public void hitungUlangTotal() {
    totalHarga = 0.0;
    for (ItemTransaksi item : daftarItem) {
        totalHarga += item.getSubtotal();
    }
    }

    public ArrayList<ItemTransaksi> getDaftarItem() {
    return daftarItem;
    }

    public Integer getIdTransaksi() {
        return idTransaksi;
    }

    public Double getTotalHarga() {
        return totalHarga;
    }

    // IMPLEMENTASI INTERFACE
    @Override
    public void cetakHeader() {
        System.out.println("========================================");
        System.out.println("           STRUK PENJUALAN BUAH          ");
        System.out.println("========================================");
        System.out.println("ID Transaksi: " + idTransaksi);
        System.out.println("Tanggal     : " + tanggal);
    }

    @Override
    public void cetakDetail() {
    // HEADER TABEL STRUK
    System.out.println("----------------------------------------");
    System.out.printf("%-3s %-12s %-6s %-10s%n",
            "No", "Nama", "Kg", "Subtotal");
    System.out.println("----------------------------------------");

    int no = 1;

    // LOOP ITEM TRANSAKSI
    for (ItemTransaksi item : daftarItem) {

        System.out.printf("%-3d %-12s %-6.1f %-10.0f%n",
                no++,                       // nomor urut
                item.getNamaBuah(),         // nama buah
                item.getBeratKg(),          // berat
                item.getSubtotal()           // subtotal
        );
    }

    // TOTAL
    System.out.println("----------------------------------------");
    System.out.println("TOTAL BAYAR : Rp " + totalHarga);
    System.out.println("========================================");
}
}