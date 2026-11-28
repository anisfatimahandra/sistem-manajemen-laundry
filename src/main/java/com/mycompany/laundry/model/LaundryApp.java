package com.mycompany.laundry.model;

public class LaundryApp extends Pelanggan implements Layanan, Transaksi {
    protected String jenisLayanan;
    protected double berat;
    protected double hargaPerKg;

    public LaundryApp(String nama, String noTelepon, String jenisLayanan,
                      double berat, double hargaPerKg) {
        super(nama, noTelepon);
        this.jenisLayanan = jenisLayanan;
        setBerat(berat);
        this.hargaPerKg = hargaPerKg;
    }

    public String getJenisLayanan() { return jenisLayanan; }
    public double getBerat() { return berat; }
    public double getHargaPerKg() { return hargaPerKg; }

    public void setJenisLayanan(String jenisLayanan) { this.jenisLayanan = jenisLayanan; }
    public void setBerat(double berat) {
        if (berat <= 0) throw new IllegalArgumentException("Berat harus lebih dari 0 Kg.");
        this.berat = berat;
    }
    public void setHargaPerKg(double hargaPerKg) {
        if (hargaPerKg < 0) throw new IllegalArgumentException("Harga tidak boleh negatif.");
        this.hargaPerKg = hargaPerKg;
    }

    @Override
    public String getJenisPelanggan() { return "Pelanggan Laundry"; }

    @Override
    public void lakukanLayanan() { }

    @Override
    public String tampilkanInfo() {
        return jenisLayanan + " - Rp" + String.format("%,.0f", hargaPerKg) + "/Kg";
    }

    @Override
    public double hitungTotal() { return berat * hargaPerKg; }
}
