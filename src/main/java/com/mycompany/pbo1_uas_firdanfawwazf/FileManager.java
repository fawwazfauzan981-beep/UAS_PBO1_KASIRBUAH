/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pbo1_uas_firdanfawwazf;

/**
 *
 * @author LENOVO
 */
import java.io.*;

public class FileManager {

    public static void simpanData(int no, int idTransaksi, double total) {
        try (FileWriter fw = new FileWriter("data_transaksi.txt", true)) {
            fw.write(
                String.format(
                    "%02d | ID Transaksi: %d | Total Bayar: Rp %.0f%n",
                    no, idTransaksi, total
                )
            );
        } catch (IOException e) {
            System.out.println("Gagal menyimpan data.");
        }
    }

    public static void bacaData() {
        try (BufferedReader br = new BufferedReader(new FileReader("data_transaksi.txt"))) {
            String baris;
            System.out.println("===== DATA TRANSAKSI =====");
            while ((baris = br.readLine()) != null) {
                System.out.println(baris);
            }
        } catch (IOException e) {
            System.out.println("File belum tersedia.");
        }
    }
}

