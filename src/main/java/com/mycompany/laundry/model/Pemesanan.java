package com.mycompany.laundry.model;

public class Pemesanan {
    private final LaundryApp laundry;
    private final String idTransaksi;

    public Pemesanan(LaundryApp laundry, String idTransaksi) {
        this.laundry = laundry;
        this.idTransaksi = idTransaksi;
    }

    public LaundryApp getLaundry() { return laundry; }
    public String getIdTransaksi() { return idTransaksi; }
    public double getTotal() { return laundry.hitungTotal(); }
}
