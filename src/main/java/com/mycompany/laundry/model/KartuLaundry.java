package com.mycompany.laundry.model;

import java.io.Serializable;

/** Komponen kartu yang dimiliki oleh satu objek Pelanggan (composition). */
public class KartuLaundry implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String nomorKartu;

    public KartuLaundry(String nomorKartu) {
        this.nomorKartu = nomorKartu;
    }

    public void tampilkanKartu() {
        System.out.println("Nomor Kartu Pelanggan: " + nomorKartu);
    }
}
