/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo1_uas_firdanfawwazf;

/**
 *
 * @author LENOVO
 */
public class Jeruk extends Buah {
    // Constructor memanggil constructor superclass
    public Jeruk(Integer id, Double stok) {
        super(id, "Jeruk", 20000.0, stok);
    }

    // METHOD OVERRIDING
    // Implementasi abstract method
    @Override
    public Double hitungHarga(Double beratKg) {
        return beratKg * getHargaPerKg();
    }
    
}
