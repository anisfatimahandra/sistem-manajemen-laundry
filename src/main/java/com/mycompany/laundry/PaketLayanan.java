package com.mycompany.laundry;

/** Objek paket dibuat terpisah dan dapat digunakan oleh transaksi (aggregation). */
public class PaketLayanan {
    private final String nama;
    private final double hargaPerKg;

    public PaketLayanan(String nama, double hargaPerKg) {
        this.nama = nama;
        this.hargaPerKg = hargaPerKg;
    }

    public String getNama() { return nama; }
    public double getHargaPerKg() { return hargaPerKg; }
}
