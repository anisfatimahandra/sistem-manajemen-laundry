package com.mycompany.laundry;

import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JOptionPane;

public class Laundry {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "SISTEM MANAJEMEN LAUNDRY");

        String nama = JOptionPane.showInputDialog("Masukkan nama pelanggan:");
        if (nama == null || nama.trim().isEmpty()) return;

        String telepon = JOptionPane.showInputDialog("Masukkan nomor telepon:");
        if (telepon == null || telepon.trim().isEmpty()) return;

        String[] pilihan = {"Cuci Kering", "Cuci Setrika", "Express"};
        String layanan = (String) JOptionPane.showInputDialog(
                null, "Pilih layanan laundry:", "Pilihan Layanan",
                JOptionPane.QUESTION_MESSAGE, null, pilihan, pilihan[0]);
        if (layanan == null) return;

        String inputBerat = JOptionPane.showInputDialog("Masukkan berat cucian (Kg):");
        if (inputBerat == null) return;

        double berat;
        try {
            berat = Double.parseDouble(inputBerat.trim().replace(",", "."));
            if (berat <= 0) {
                throw new BeratTidakValidException("Berat harus lebih dari 0 Kg.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Berat harus berupa angka.");
            return;
        } catch (BeratTidakValidException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return;
        }

        double harga;
        LaundryApp pesanan;
        switch (layanan) {
            case "Cuci Kering":
                harga = 7000;
                pesanan = new LaundryApp(nama, telepon, layanan, berat, harga);
                break;
            case "Cuci Setrika":
                harga = 10000;
                pesanan = new LaundryApp(nama, telepon, layanan, berat, harga);
                break;
            default:
                harga = 15000;
                pesanan = new LaundryExpress(nama, telepon, layanan, berat, harga, 0);
                break;
        }

        // Aggregation: objek paket dibuat terpisah, lalu ditambahkan ke transaksi.
        PaketLayanan paketKering = new PaketLayanan("Cuci Kering", 7000);
        PaketLayanan paketSetrika = new PaketLayanan("Cuci Setrika", 10000);
        pesanan.tambahPaket(paketKering);
        pesanan.tambahPaket(paketSetrika);

        double total = pesanan.hitungTotal();
        String rincian = " RINCIAN PESANAN LAUNDRY \n\n"
                + "Nama Pelanggan : " + nama + "\n"
                + "No. Telepon    : " + telepon + "\n"
                + "Jenis Layanan  : " + layanan + "\n"
                + "Berat Cucian   : " + berat + " Kg\n"
                + "Harga per Kg   : Rp" + harga + "\n"
                + "Total Bayar    : Rp" + total;
        JOptionPane.showMessageDialog(null, rincian);

        int konfirmasi = JOptionPane.showConfirmDialog(null,
                "Proses pembayaran tunai sebesar Rp" + total + "?",
                "Pembayaran", JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {
            Pembayaran pembayaran = new PembayaranTunai();
            pembayaran.prosesPembayaran(total);
            JOptionPane.showMessageDialog(null, "Pembayaran berhasil!");

            // OOPper11: simpan/baca file teks dan objek transaksi.
            pesanan.prosesFile();

            // ArrayList: menyimpan daftar transaksi laundry.
            ArrayList<LaundryApp> daftarTransaksi = new ArrayList<>();
            daftarTransaksi.add(pesanan);

            // HashMap: menyimpan total pembayaran berdasarkan nomor telepon.
            HashMap<String, Double> dataPembayaran = new HashMap<>();
            dataPembayaran.put(telepon, total);

            System.out.println("\\n=== DAFTAR TRANSAKSI ===");
            for (LaundryApp transaksi : daftarTransaksi) {
                transaksi.tampilkanTransaksi();
                System.out.println("--------------------");
            }
            System.out.println("Jumlah transaksi: " + daftarTransaksi.size());

            System.out.println("\\n=== DATA PEMBAYARAN ===");
            System.out.println("Pembayaran pelanggan " + nama + ": Rp"
                    + dataPembayaran.get(telepon));

            // Association: transaksi berinteraksi dengan objek pelanggan.
            pesanan.layaniPelanggan(pesanan);

            try {
                pesanan.tampilkanDaftarPaket();
                pesanan.lakukanLayanan();
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            } finally {
                System.out.println("Proses transaksi laundry selesai.");
            }
        }
    }
}
