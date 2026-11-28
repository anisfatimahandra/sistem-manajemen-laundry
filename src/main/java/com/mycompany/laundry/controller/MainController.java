package com.mycompany.laundry.controller;

import com.mycompany.laundry.model.*;
import com.mycompany.laundry.view.MainView;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.UUID;

public class MainController {
    private final MainView view;
    private Pemesanan pemesanan;

    public MainController(MainView view) {
        this.view = view;
        view.getHitungButton().addActionListener(e -> hitungPesanan());
        view.getBayarButton().addActionListener(e -> prosesPembayaran());
        view.getResetButton().addActionListener(e -> {
            pemesanan = null;
            view.resetForm();
        });
    }

    private void hitungPesanan() {
        try {
            String nama = view.getNama();
            String telepon = view.getTelepon();
            if (nama.isBlank()) throw new IllegalArgumentException("Nama pelanggan wajib diisi.");
            if (telepon.isBlank()) throw new IllegalArgumentException("Nomor telepon wajib diisi.");
            if (!telepon.matches("[0-9+\\- ]{8,16}"))
                throw new IllegalArgumentException("Nomor telepon hanya boleh berisi angka, +, atau -, minimal 8 digit.");

            double berat = Double.parseDouble(view.getBerat().replace(",", "."));
            if (berat <= 0) throw new IllegalArgumentException("Berat cucian harus lebih dari 0 Kg.");

            String jenis = view.getLayanan();
            double harga = switch (jenis) {
                case "Cuci Kering" -> 7000;
                case "Cuci Setrika" -> 10000;
                case "Express" -> 15000;
                default -> throw new IllegalArgumentException("Jenis layanan tidak dikenal.");
            };
            double biayaExpress = jenis.equals("Express") ? 10000 : 0;

            LaundryApp laundry = jenis.equals("Express")
                ? new LaundryExpress(nama, telepon, jenis, berat, harga, biayaExpress)
                : new LaundryApp(nama, telepon, jenis, berat, harga);
            String id = "LY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            pemesanan = new Pemesanan(laundry, id);

            String rincian = "ID TRANSAKSI : " + id + "\n"
                + "Nama          : " + nama + "\n"
                + "No. Telepon   : " + telepon + "\n"
                + "Jenis layanan : " + jenis + "\n"
                + "Berat cucian  : " + berat + " Kg\n"
                + "Harga per Kg  : " + rupiah(harga) + "\n"
                + (jenis.equals("Express") ? "Biaya express : " + rupiah(biayaExpress) + "\n" : "")
                + "----------------------------------------\n"
                + "TOTAL BAYAR   : " + rupiah(pemesanan.getTotal()) + "\n\n"
                + "Status        : Menunggu pembayaran";
            view.setHasil(rincian);
            view.setBayarEnabled(true);
        } catch (NumberFormatException ex) {
            view.showError("Berat cucian harus berupa angka. Contoh: 2.5");
        } catch (IllegalArgumentException ex) {
            view.showError(ex.getMessage());
        }
    }

    private void prosesPembayaran() {
        if (pemesanan == null) return;
        String total = rupiah(pemesanan.getTotal());
        if (!view.confirmPayment(total)) return;
        Pembayaran pembayaran = new PembayaranTunai();
        String hasil = pembayaran.prosesPembayaran(pemesanan.getTotal());
        view.setHasil(viewTextPaid(hasil));
        view.setBayarEnabled(false);
        view.showMessage(hasil);
    }

    private String viewTextPaid(String paymentMessage) {
        String current = "Pembayaran berhasil.";
        return "TRANSAKSI SELESAI\n\n" + paymentMessage
            + "\n\nPesanan laundry berhasil dicatat. Silakan simpan ID transaksi pada rincian sebelumnya.";
    }

    private String rupiah(double value) {
        return NumberFormat.getCurrencyInstance(new Locale("id", "ID")).format(value);
    }
}
