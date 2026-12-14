package com.mycompany.laundry;

/** Komponen kartu yang dimiliki oleh satu objek Pelanggan (composition). */
public class KartuLaundry {
    private final String nomorKartu;

    public KartuLaundry(String nomorKartu) {
        this.nomorKartu = nomorKartu;
    }

    public void tampilkanKartu() {
        System.out.println("Nomor Kartu Pelanggan: " + nomorKartu);
    }
}
