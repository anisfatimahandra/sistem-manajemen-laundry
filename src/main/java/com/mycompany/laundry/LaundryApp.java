package com.mycompany.laundry;

import java.util.ArrayList;
import java.util.List;

public class LaundryApp extends Pelanggan implements Layanan, Transaksi {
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

    public double hitungTotal(double diskon) { return hitungTotal() - diskon; }
}
