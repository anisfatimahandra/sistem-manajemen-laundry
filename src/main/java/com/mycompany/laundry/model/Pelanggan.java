package com.mycompany.laundry.model;

import java.io.Serializable;

public abstract class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String nama;
    protected String noTelepon;
    private final KartuLaundry kartu;

    public Pelanggan(String nama, String noTelepon) {
        this.nama = nama;
        this.noTelepon = noTelepon;
        // Composition: kartu dibuat dan dimiliki oleh objek pelanggan.
        this.kartu = new KartuLaundry(noTelepon);
    }

    public abstract String getJenisPelanggan();

    public void tampilkanIdentitas() {
        System.out.println("Nama       : " + nama);
        System.out.println("No Telepon : " + noTelepon);
        System.out.println("Jenis      : " + getJenisPelanggan());
        kartu.tampilkanKartu();
    }

    public String getNama() { return nama; }
    public String getNoTelepon() { return noTelepon; }
}
