/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo1_uas_firdanfawwazf;

/**
 *
 * @author LENOVO
 */
// ABSTRACT CLASS
// Berperan sebagai SUPERCLASS (induk)
// Tidak bisa dibuat objek langsung
// Digunakan untuk pewarisan (Inheritance)
public abstract class Buah {
    // ENKAPSULASI
    // Atribut dibuat private agar tidak bisa diakses langsung
    private Integer idBuah;
    private String nama;
    private Double hargaPerKg;
    private Double stokKg;

    // CONSTRUCTOR BERPAREMETER
    // Digunakan oleh subclass
    public Buah(Integer idBuah, String nama, Double hargaPerKg, Double stokKg) {
        this.idBuah = idBuah;
        this.nama = nama;
        this.hargaPerKg = hargaPerKg;
        this.stokKg = stokKg;
    }

    // ABSTRACT METHOD
    // Wajib dioverride oleh subclass
    // Inilah dasar POLYMORPHISM
    public abstract Double hitungHarga(Double beratKg);

    // GETTER (ENKAPSULASI)
    public String getNama() {
        return nama;
    }

    public Double getHargaPerKg() {
        return hargaPerKg;
    }

    public Double getStokKg() {
        return stokKg;
    }

    // Method untuk mengurangi stok
    public void kurangiStok(Double berat) {
        stokKg -= berat;
    }
    }//Saya menggunakan abstract class karena semua buah memiliki atribut yang sama, 
     //tetapi cara perhitungannya bisa berbeda.