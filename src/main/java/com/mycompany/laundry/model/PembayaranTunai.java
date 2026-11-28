package com.mycompany.laundry.model;

import java.text.NumberFormat;
import java.util.Locale;

public class PembayaranTunai implements Pembayaran {
    @Override
    public String prosesPembayaran(double total) {
        return "Pembayaran tunai sebesar " + formatRupiah(total) + " berhasil.";
    }

    private String formatRupiah(double nilai) {
        return NumberFormat.getCurrencyInstance(new Locale("id", "ID")).format(nilai);
    }
}
