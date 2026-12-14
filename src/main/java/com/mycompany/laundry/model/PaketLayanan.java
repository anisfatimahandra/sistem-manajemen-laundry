package com.mycompany.laundry.model;

import java.io.Serializable;

/** Objek paket dibuat terpisah dan dapat digunakan oleh transaksi (aggregation). */
public class PaketLayanan implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nama;
    private final double hargaPerKg;

    public PaketLayanan(String nama, double hargaPerKg) {
        this.nama = nama;
        this.hargaPerKg = hargaPerKg;
    }

    public String getNama() { return nama; }
    public double getHargaPerKg() { return hargaPerKg; }
}
