/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo1_uas_firdanfawwazf;

/**
 *
 * @author LENOVO
 */
// Class ini merepresentasikan 1 item dalam transaksi
// Contoh: Mengubah kg Anggur 
public class ItemTransaksi {
    private Buah buah;
    private Double beratKg;
    private Double subtotal;

    public ItemTransaksi(Buah buah, Double beratKg) {
        this.buah = buah;
        this.beratKg = beratKg;
        this.subtotal = buah.hitungHarga(beratKg);
    }

    public String getNamaBuah() {
        return buah.getNama();
    }

    public Double getBeratKg() {
        return beratKg;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    // METHOD PENTING UNTUK UBAH DATA
    public void ubahBerat(Double beratBaru) {
        this.beratKg = beratBaru;
        this.subtotal = buah.hitungHarga(beratBaru);
    }
}
