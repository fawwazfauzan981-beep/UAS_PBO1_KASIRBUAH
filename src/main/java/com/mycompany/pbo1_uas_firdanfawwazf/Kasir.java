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
import java.util.Scanner;

// Class Kasir sebagai pengelola menu
public class Kasir {
    private Scanner input = new Scanner(System.in);

    // Menyimpan semua data transaksi
    private ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

    public void tampilMenu() {
        System.out.println("\n=== MENU KASIR BUAH Ndan ===");
        System.out.println("1. Tambah Data");
        System.out.println("2. Tampilkan Data");
        System.out.println("3. Cari Data");
        System.out.println("4. Ubah Data");
        System.out.println("5. Cek Status Kasir");
        System.out.println("6. Keluar");
        System.out.print("Pilih: ");
    }

    public void jalankan() {
        int pilih;
        do {
            tampilMenu();
            pilih = input.nextInt();

            switch (pilih) {
                case 1 -> tambahData();
                case 2 -> tampilkanData();
                case 3 -> cariData();
                case 4 -> ubahData();
                case 5 -> cekStatus();
                case 6 -> System.out.println("Keluar program.");
                default -> System.out.println("Menu tidak valid!");
            }
        } while (pilih != 6);
    }

    private void tambahData() {
        System.out.print("Masukkan ID Transaksi: ");
    Integer id = input.nextInt();

    // Membuat 1 transaksi
    Transaksi transaksi = new Transaksi(id, "02-02-2026");

    char lanjut;

    do {
        System.out.println("Pilih Buah:");
        System.out.println("[1] Anggur   [2] Pisang   [3] Jeruk");
        System.out.println("[4] Alpukat  [5] Buah Naga");
        System.out.print("Pilihan: ");

        int pilihBuah = input.nextInt();

        System.out.print("Masukkan berat (kg): ");
        Double berat = input.nextDouble();

        // ==================================
        // POLYMORPHISM DIMULAI DI SINI
        // ==================================
        Buah buah = null;

        switch (pilihBuah) {
            case 1 -> buah = new Anggur(1, 20.0);
            case 2 -> buah = new Pisang(2, 30.0);
            case 3 -> buah = new Jeruk(3, 25.0);
            case 4 -> buah = new Alpukat(4, 15.0);
            case 5 -> buah = new Buah_Naga(5, 10.0);
            default -> {
                System.out.println("Pilihan buah tidak valid!");
                return;
            }
        }

        // Method yang dipanggil SAMA,
        // tapi implementasinya tergantung objek buah
        transaksi.tambahBuah(buah, berat);

        System.out.print("Tambah buah lagi? (y/n): ");
        lanjut = input.next().charAt(0);

    } while (lanjut == 'y' || lanjut == 'Y');

    // Simpan transaksi ke list
    daftarTransaksi.add(transaksi);

    // Cetak struk
    transaksi.cetakHeader();
    transaksi.cetakDetail();

    // Simpan ke file
   
    int no = daftarTransaksi.size();

    FileManager.simpanData(
            no,
            transaksi.getIdTransaksi(),
            transaksi.getTotalHarga()
    );

    System.out.println("Transaksi berhasil disimpan.");
}

    private void tampilkanData() {
    FileManager.bacaData();
    }

    private void cariData() {
        System.out.print("Masukkan ID Transaksi: ");
        int idCari = input.nextInt();

    boolean ditemukan = false;

    for (Transaksi t : daftarTransaksi) {
        if (t.getIdTransaksi()== idCari) {
            System.out.println("\n=== TRANSAKSI DITEMUKAN ===");
            t.cetakHeader();   // Polymorphism
            t.cetakDetail();   // Polymorphism
            ditemukan = true;
            break;
        }
    }

    if (!ditemukan) {
        System.out.println("Data tidak ditemukan.");
    }
    }

    private void ubahData() {

    System.out.print("Masukkan ID Transaksi yang ingin diubah: ");
    Integer id = input.nextInt();

    for (Transaksi t : daftarTransaksi) {

        if (t.getIdTransaksi().equals(id)) {

            // Tampilkan isi transaksi
            t.cetakHeader();
            t.cetakDetail();

            System.out.print("Pilih nomor item yang ingin diubah: ");
            int nomorItem = input.nextInt();

            // Ambil item transaksi
            ItemTransaksi item =
                t.getDaftarItem().get(nomorItem - 1);

            System.out.println(
                "Buah: " + item.getNamaBuah() +
                ", Berat lama: " + item.getBeratKg() + " kg"
            );

            System.out.print("Masukkan berat baru (kg): ");
            Double beratBaru = input.nextDouble();

            // ==============================
            // INI INTI FITUR UBAH DATA
            // ==============================
            item.ubahBerat(beratBaru);

            // Hitung ulang total transaksi
            t.hitungUlangTotal();

            System.out.println("Data berhasil diubah.");
            t.cetakDetail();
            return;
        }
        }

         System.out.println("Transaksi tidak ditemukan.");
        }


    private void cekStatus() {
         int jumlahTransaksi = daftarTransaksi.size();
        double totalOmzet = 0;

        // Menjumlahkan total omzet dari seluruh transaksi
        for (Transaksi t : daftarTransaksi) {
        totalOmzet += t.getTotalHarga(); // POLYMORPHISM (akses via objek transaksi)
        }

        System.out.println("\n===== STATUS KASIR =====");
        System.out.println("Jumlah Transaksi : " + jumlahTransaksi);
        System.out.println("Total Omzet      : Rp " + totalOmzet);

        // Bonus profesional (opsional tapi aman)
         if (jumlahTransaksi > 0) {
        System.out.println("Rata-rata Transaksi : Rp " + (totalOmzet / jumlahTransaksi));
        } else {
        System.out.println("Rata-rata Transaksi : Rp 0");
        }

        System.out.println("========================");
        }
    
}

