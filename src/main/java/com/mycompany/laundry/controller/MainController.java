package com.mycompany.laundry.controller;

import com.mycompany.laundry.model.*;
import com.mycompany.laundry.view.MainView;
import java.util.ArrayList;
import java.util.HashMap;
import javafx.scene.control.Alert;

public class MainController {
    private final MainView view;
    private LaundryApp pesanan;
    private final ArrayList<LaundryApp> daftarTransaksi = new ArrayList<>();
    private final HashMap<String, Double> dataPembayaran = new HashMap<>();

    public MainController(MainView view) {
        this.view = view;
        view.getBtnProses().setOnAction(e -> buatPesanan());
        view.getBtnReset().setOnAction(e -> resetForm());
        view.getBtnData().setOnAction(e -> tampilkanTransaksi());
        view.getBtnKartu().setOnAction(e -> tampilkanKartu());
        view.getBtnPaket().setOnAction(e -> tampilkanPaket());
        view.getBtnLayanan().setOnAction(e -> prosesLayanan());
        view.getBtnBayar().setOnAction(e -> prosesPembayaran());
        view.getBtnBersihkan().setOnAction(e -> view.clearOutput());
    }

    private void buatPesanan() {
        String nama = view.getNamaInput().trim();
        String telepon = view.getTeleponInput().trim();
        String layanan = view.getLayananInput();
        String inputBerat = view.getBeratInput().trim();

        if (nama.isEmpty() || telepon.isEmpty() || inputBerat.isEmpty()) {
            peringatan("Semua data pelanggan dan berat cucian wajib diisi.");
            return;
        }

        final double berat;
        try {
            berat = Double.parseDouble(inputBerat.replace(",", "."));
            if (berat <= 0) throw new BeratTidakValidException("Berat harus lebih dari 0 Kg.");
        } catch (NumberFormatException ex) {
            peringatan("Berat cucian harus berupa angka.");
            return;
        } catch (BeratTidakValidException ex) {
            peringatan(ex.getMessage());
            return;
        }

        double harga;
        switch (layanan) {
            case "Cuci Kering": harga = 7000; pesanan = new LaundryApp(nama,telepon,layanan,berat,harga); break;
            case "Cuci Setrika": harga = 10000; pesanan = new LaundryApp(nama,telepon,layanan,berat,harga); break;
            default: harga = 15000; pesanan = new LaundryExpress(nama,telepon,layanan,berat,harga,0); break;
        }
        pesanan.tambahPaket(new PaketLayanan("Cuci Kering",7000));
        pesanan.tambahPaket(new PaketLayanan("Cuci Setrika",10000));

        double total = pesanan.hitungTotal();
        view.tampilkanInformasi(nama,telepon,layanan,berat,total);
        view.setStatus("Pesanan berhasil dibuat. Silakan periksa transaksi dan lakukan pembayaran.");
        view.appendOutput("\nPesanan berhasil dibuat.\nPelanggan: "+nama+"\nLayanan: "+layanan+
                "\nBerat: "+berat+" Kg\nTotal: Rp"+total+"\n");
    }

    private boolean cekPesanan() {
        if (pesanan == null) { peringatan("Buat pesanan terlebih dahulu."); return false; }
        return true;
    }

    private void tampilkanTransaksi() {
        if (!cekPesanan()) return;
        view.appendOutput("\n=== RINCIAN TRANSAKSI ===\nNama: "+pesanan.getNama()+
                "\nNo. Telepon: "+pesanan.getNoTelepon()+
                "\nJenis Layanan: "+pesanan.getJenisLayanan()+
                "\nBerat: "+pesanan.getBerat()+" Kg"+
                "\nHarga/Kg: Rp"+pesanan.getHargaPerKg()+
                "\nTotal: Rp"+pesanan.hitungTotal()+"\n");
    }

    private void tampilkanKartu() {
        if (!cekPesanan()) return;
        view.appendOutput("\n=== KARTU PELANGGAN ===\nNama: "+pesanan.getNama()+
                "\nNomor kartu: "+pesanan.getNoTelepon()+
                "\nJenis: "+pesanan.getJenisPelanggan()+"\n");
    }

    private void tampilkanPaket() {
        view.appendOutput("\n=== DAFTAR PAKET LAYANAN ===\n"+
                "- Cuci Kering (Rp7.000/Kg)\n"+
                "- Cuci Setrika (Rp10.000/Kg)\n"+
                "- Express (Rp15.000/Kg)\n");
    }

    private void prosesLayanan() {
        if (!cekPesanan()) return;
        view.appendOutput("\n=== PROSES LAYANAN ===\n"+pesanan.getNama()+
                " menggunakan layanan "+pesanan.getJenisLayanan()+
                ".\nLayanan laundry sedang diproses.\n");
    }

    private void prosesPembayaran() {
        if (!cekPesanan()) return;
        double total = pesanan.hitungTotal();
        Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION);
        konfirmasi.setTitle("Konfirmasi Pembayaran");
        konfirmasi.setHeaderText("Pembayaran Laundry");
        konfirmasi.setContentText("Proses pembayaran tunai sebesar Rp"+total+"?");
        if (konfirmasi.showAndWait().filter(b -> b == javafx.scene.control.ButtonType.OK).isEmpty()) return;

        Pembayaran pembayaran = new PembayaranTunai();
        pembayaran.prosesPembayaran(total);
        pesanan.prosesFile();
        daftarTransaksi.add(pesanan);
        dataPembayaran.put(pesanan.getNoTelepon(),total);
        view.appendOutput("\nPembayaran berhasil sebesar Rp"+total+".\n"+
                "Data transaksi disimpan ke data_transaksi.txt\n"+
                "Objek disimpan ke transaksi_laundry.ser\n"+
                "Jumlah transaksi: "+daftarTransaksi.size()+"\n"+
                "Data pembayaran: Rp"+dataPembayaran.get(pesanan.getNoTelepon())+"\n");
        view.alert(Alert.AlertType.INFORMATION,"Informasi","Pembayaran berhasil dan data transaksi sudah diproses.");
    }

    private void resetForm() {
        view.clearForm(); view.resetInfo(); pesanan=null;
        view.setStatus("Form berhasil direset. Silakan buat pesanan baru.");
        view.appendOutput("\nForm berhasil direset.\n");
    }

    private void peringatan(String pesan) {
        view.alert(Alert.AlertType.WARNING,"Data belum valid",pesan);
    }
}
