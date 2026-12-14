package com.mycompany.laundry;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class LaundryApp extends Pelanggan implements Layanan, Transaksi {
    private static final long serialVersionUID = 1L;
    protected String jenisLayanan;
    protected double berat;
    protected double hargaPerKg;
    private final List<PaketLayanan> daftarPaket = new ArrayList<>();

    public LaundryApp(String nama, String noTelepon, String jenisLayanan,
                      double berat, double hargaPerKg) {
        super(nama, noTelepon);
        this.jenisLayanan = jenisLayanan;
        setBerat(berat);
        this.hargaPerKg = hargaPerKg;
    }

    public String getJenisLayanan() { return jenisLayanan; }
    public void setJenisLayanan(String jenisLayanan) { this.jenisLayanan = jenisLayanan; }
    public double getBerat() { return berat; }
    public void setBerat(double berat) { this.berat = berat > 0 ? berat : 0; }
    public double getHargaPerKg() { return hargaPerKg; }
    public void setHargaPerKg(double hargaPerKg) { this.hargaPerKg = hargaPerKg; }

    public void tambahPaket(PaketLayanan paket) {
        daftarPaket.add(paket);
    }

    public void tampilkanDaftarPaket() {
        System.out.println("Daftar paket layanan:");
        for (PaketLayanan paket : daftarPaket) {
            System.out.println("- " + paket.getNama() + " (Rp"
                    + paket.getHargaPerKg() + "/Kg)");
        }
    }

    // Association: transaksi berinteraksi dengan pelanggan tanpa memilikinya.
    public void layaniPelanggan(Pelanggan pelanggan) {
        System.out.println("Transaksi laundry melayani " + pelanggan.getNama());
    }

    @Override
    public String getJenisPelanggan() { return "Pelanggan Laundry"; }

    @Override
    public void lakukanLayanan() {
        System.out.println(nama + " menggunakan layanan " + jenisLayanan + ".");
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Layanan: " + jenisLayanan
                + " dengan harga Rp" + hargaPerKg + "/Kg");
    }

    @Override
    public double hitungTotal() { return berat * hargaPerKg; }

    @Override
    public void tampilkanTransaksi() {
        System.out.println("=== DATA LAUNDRY ===");
        tampilkanIdentitas();
        System.out.println("Jenis Layanan : " + jenisLayanan);
        System.out.println("Berat         : " + berat + " Kg");
        System.out.println("Harga / Kg    : Rp" + hargaPerKg);
        System.out.println("Total Bayar   : Rp" + hitungTotal());
    }


    /**
     * Materi OOPper11:
     * 1. Menyimpan dan membaca rincian transaksi melalui file teks.
     * 2. Serialization untuk menyimpan objek transaksi.
     * 3. Deserialization untuk membaca kembali objek transaksi.
     *
     * File dibuat di folder utama project (folder yang berisi pom.xml).
     */
    public void prosesFile() {
        String namaFileTeks = "data_transaksi.txt";
        String namaFileObjek = "transaksi_laundry.ser";

        System.out.println("\n=== MENYIMPAN FILE TEKS ===");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFileTeks))) {
            writer.write("DATA TRANSAKSI LAUNDRY");
            writer.newLine();
            writer.write("Nama Pelanggan : " + getNama());
            writer.newLine();
            writer.write("No. Telepon    : " + noTelepon);
            writer.newLine();
            writer.write("Jenis Layanan  : " + jenisLayanan);
            writer.newLine();
            writer.write("Berat Cucian   : " + berat + " Kg");
            writer.newLine();
            writer.write("Harga per Kg   : Rp" + hargaPerKg);
            writer.newLine();
            writer.write("Total Bayar    : Rp" + hitungTotal());
            writer.newLine();
            System.out.println("Data transaksi berhasil disimpan ke " + namaFileTeks);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file teks: " + e.getMessage());
            return;
        }

        System.out.println("\n=== MEMBACA FILE TEKS ===");
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFileTeks))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file teks: " + e.getMessage());
        }

        System.out.println("\n=== SERIALIZATION ===");
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(namaFileObjek))) {
            output.writeObject(this);
            System.out.println("Objek transaksi berhasil disimpan ke " + namaFileObjek);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan objek: " + e.getMessage());
            return;
        }

        System.out.println("\n=== DESERIALIZATION ===");
        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(namaFileObjek))) {
            LaundryApp data = (LaundryApp) input.readObject();
            System.out.println("Objek transaksi berhasil dibaca kembali.");
            data.tampilkanTransaksi();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Gagal membaca objek: " + e.getMessage());
        }
    }

    public double hitungTotal(double diskon) { return hitungTotal() - diskon; }
}
