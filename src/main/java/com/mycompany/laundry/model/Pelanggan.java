package com.mycompany.laundry.model;

public abstract class Pelanggan {
    protected String nama;
    protected String noTelepon;

    public Pelanggan(String nama, String noTelepon) {
        this.nama = nama;
        this.noTelepon = noTelepon;
    }

    public String getNama() { return nama; }
    public String getNoTelepon() { return noTelepon; }
    public abstract String getJenisPelanggan();

    public void setNama(String nama) { this.nama = nama; }
    public void setNoTelepon(String noTelepon) { this.noTelepon = noTelepon; }
}
