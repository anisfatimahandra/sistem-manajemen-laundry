package com.mycompany.laundry.model;

public class LaundryExpress extends LaundryApp {
    private double biayaExpress;

    public LaundryExpress(String nama, String noTelepon, String jenisLayanan,
                          double berat, double hargaPerKg, double biayaExpress) {
        super(nama, noTelepon, jenisLayanan, berat, hargaPerKg);
        this.biayaExpress = biayaExpress;
    }

    public double getBiayaExpress() { return biayaExpress; }
    public void setBiayaExpress(double biayaExpress) {
        if (biayaExpress < 0) throw new IllegalArgumentException("Biaya express tidak boleh negatif.");
        this.biayaExpress = biayaExpress;
    }

    @Override
    public String getJenisPelanggan() { return "Pelanggan Laundry Express"; }

    @Override
    public double hitungTotal() { return super.hitungTotal() + biayaExpress; }
}
