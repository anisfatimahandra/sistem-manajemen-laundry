package com.mycompany.laundry;

import java.util.ArrayList;
import java.util.HashMap;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Aplikasi Laundry - lanjutan materi OOPper12.
 * JavaFX GUI, komponen kontrol, dan Event Handling.
 */
public class Laundry extends Application {

    private TextField namaField;
    private TextField teleponField;
    private TextField beratField;
    private ComboBox<String> layananCombo;
    private TextArea outputArea;

    private LaundryApp pesanan;
    private final ArrayList<LaundryApp> daftarTransaksi = new ArrayList<>();
    private final HashMap<String, Double> dataPembayaran = new HashMap<>();

    @Override
    public void start(Stage primaryStage) {
        Label title = new Label("SISTEM MANAJEMEN LAUNDRY");
        Label subtitle = new Label("Pengelolaan Data Pelanggan dan Transaksi");

        namaField = new TextField();
        namaField.setPromptText("Masukkan nama pelanggan");

        teleponField = new TextField();
        teleponField.setPromptText("Masukkan nomor telepon");

        beratField = new TextField();
        beratField.setPromptText("Berat cucian dalam Kg");

        layananCombo = new ComboBox<>(FXCollections.observableArrayList(
                "Cuci Kering", "Cuci Setrika", "Express"));
        layananCombo.getSelectionModel().selectFirst();
        layananCombo.setMaxWidth(Double.MAX_VALUE);

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(10);
        form.addRow(0, new Label("Nama Pelanggan:"), namaField);
        form.addRow(1, new Label("Nomor Telepon:"), teleponField);
        form.addRow(2, new Label("Jenis Layanan:"), layananCombo);
        form.addRow(3, new Label("Berat Cucian:"), beratField);
        form.setAlignment(Pos.CENTER_LEFT);
        namaField.setMaxWidth(Double.MAX_VALUE);
        teleponField.setMaxWidth(Double.MAX_VALUE);
        beratField.setMaxWidth(Double.MAX_VALUE);

        Button btnProses = new Button("Buat Pesanan");
        Button btnData = new Button("Tampilkan Transaksi");
        Button btnKartu = new Button("Tampilkan Kartu");
        Button btnPaket = new Button("Daftar Paket");
        Button btnLayanan = new Button("Proses Layanan");
        Button btnBayar = new Button("Bayar & Simpan");
        Button btnBersihkan = new Button("Bersihkan");

        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(12);
        outputArea.setPromptText("Informasi transaksi akan ditampilkan di sini...");

        // Event Handling: setiap tombol menjalankan metode melalui setOnAction.
        btnProses.setOnAction(event -> buatPesanan());
        btnData.setOnAction(event -> tampilkanTransaksi());
        btnKartu.setOnAction(event -> tampilkanKartu());
        btnPaket.setOnAction(event -> tampilkanPaket());
        btnLayanan.setOnAction(event -> prosesLayanan());
        btnBayar.setOnAction(event -> prosesPembayaran());
        btnBersihkan.setOnAction(event -> bersihkanForm());

        HBox row1 = new HBox(8, btnProses, btnData, btnKartu);
        HBox row2 = new HBox(8, btnPaket, btnLayanan, btnBayar, btnBersihkan);
        row1.setAlignment(Pos.CENTER_LEFT);
        row2.setAlignment(Pos.CENTER_LEFT);

        VBox content = new VBox(12,
                new Label("INPUT DATA PESANAN"),
                form,
                new Label("AKSI LAUNDRY"),
                row1,
                row2,
                new Label("OUTPUT PROGRAM"),
                outputArea);
        content.setPadding(new Insets(20));

        VBox header = new VBox(5, title, subtitle);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(18));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(content);

        Scene scene = new Scene(root, 850, 650);
        primaryStage.setTitle("Sistem Manajemen Laundry - OOP Pertemuan 12");
        primaryStage.setScene(scene);
        primaryStage.show();

        outputArea.appendText("Selamat datang di Sistem Manajemen Laundry.\n");
        outputArea.appendText("Isi data pelanggan, lalu klik Buat Pesanan.\n");
    }

    private void buatPesanan() {
        String nama = namaField.getText().trim();
        String telepon = teleponField.getText().trim();
        String layanan = layananCombo.getValue();
        String inputBerat = beratField.getText().trim();

        if (nama.isEmpty() || telepon.isEmpty() || inputBerat.isEmpty()) {
            tampilkanPeringatan("Semua data pelanggan dan berat cucian wajib diisi.");
            return;
        }

        final double berat;
        try {
            berat = Double.parseDouble(inputBerat.replace(",", "."));
            if (berat <= 0) {
                throw new BeratTidakValidException("Berat harus lebih dari 0 Kg.");
            }
        } catch (NumberFormatException e) {
            tampilkanPeringatan("Berat cucian harus berupa angka.");
            return;
        } catch (BeratTidakValidException e) {
            tampilkanPeringatan(e.getMessage());
            return;
        }

        double harga;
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

        // Aggregation dari project sebelumnya tetap dipertahankan.
        pesanan.tambahPaket(new PaketLayanan("Cuci Kering", 7000));
        pesanan.tambahPaket(new PaketLayanan("Cuci Setrika", 10000));

        outputArea.appendText("\nPesanan berhasil dibuat.\n");
        outputArea.appendText("Pelanggan: " + nama + "\n");
        outputArea.appendText("Layanan: " + layanan + "\n");
        outputArea.appendText("Berat: " + berat + " Kg\n");
        outputArea.appendText("Total: Rp" + pesanan.hitungTotal() + "\n");
        outputArea.appendText("Silakan periksa transaksi, lalu lakukan pembayaran.\n");
    }

    private void tampilkanTransaksi() {
        if (!cekPesanan()) return;
        outputArea.appendText("\n=== RINCIAN TRANSAKSI ===\n");
        outputArea.appendText("Nama: " + pesanan.getNama() + "\n");
        outputArea.appendText("No. Telepon: " + pesanan.getNoTelepon() + "\n");
        outputArea.appendText("Jenis Layanan: " + pesanan.getJenisLayanan() + "\n");
        outputArea.appendText("Berat: " + pesanan.getBerat() + " Kg\n");
        outputArea.appendText("Harga/Kg: Rp" + pesanan.getHargaPerKg() + "\n");
        outputArea.appendText("Total: Rp" + pesanan.hitungTotal() + "\n");
    }

    private void tampilkanKartu() {
        if (!cekPesanan()) return;
        outputArea.appendText("\n=== KARTU PELANGGAN ===\n");
        pesanan.tampilkanIdentitas();
        outputArea.appendText("Nama: " + pesanan.getNama() + "\n");
        outputArea.appendText("Nomor kartu: " + pesanan.getNoTelepon() + "\n");
    }

    private void tampilkanPaket() {
        if (!cekPesanan()) return;
        outputArea.appendText("\n=== DAFTAR PAKET LAYANAN ===\n");
        outputArea.appendText("- Cuci Kering (Rp7.000/Kg)\n");
        outputArea.appendText("- Cuci Setrika (Rp10.000/Kg)\n");
        outputArea.appendText("- Express (Rp15.000/Kg)\n");
    }

    private void prosesLayanan() {
        if (!cekPesanan()) return;
        outputArea.appendText("\n=== PROSES LAYANAN ===\n");
        outputArea.appendText(pesanan.getNama() + " menggunakan layanan "
                + pesanan.getJenisLayanan() + ".\n");
        outputArea.appendText("Layanan laundry sedang diproses.\n");
    }

    private void prosesPembayaran() {
        if (!cekPesanan()) return;
        double total = pesanan.hitungTotal();
        Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION);
        konfirmasi.setTitle("Konfirmasi Pembayaran");
        konfirmasi.setHeaderText("Pembayaran Laundry");
        konfirmasi.setContentText("Proses pembayaran tunai sebesar Rp" + total + "?");

        if (konfirmasi.showAndWait().filter(button ->
                button == javafx.scene.control.ButtonType.OK).isEmpty()) {
            return;
        }

        Pembayaran pembayaran = new PembayaranTunai();
        pembayaran.prosesPembayaran(total);
        pesanan.prosesFile();

        daftarTransaksi.add(pesanan);
        dataPembayaran.put(pesanan.getNoTelepon(), total);

        outputArea.appendText("\nPembayaran berhasil sebesar Rp" + total + ".\n");
        outputArea.appendText("Data transaksi disimpan ke data_transaksi.txt\n");
        outputArea.appendText("Objek disimpan ke transaksi_laundry.ser\n");
        outputArea.appendText("Jumlah transaksi: " + daftarTransaksi.size() + "\n");
        outputArea.appendText("Data pembayaran: Rp" + dataPembayaran.get(pesanan.getNoTelepon()) + "\n");
        tampilkanPesan("Pembayaran berhasil dan data transaksi sudah diproses.");
    }

    private boolean cekPesanan() {
        if (pesanan == null) {
            tampilkanPeringatan("Buat pesanan terlebih dahulu.");
            return false;
        }
        return true;
    }

    private void bersihkanForm() {
        namaField.clear();
        teleponField.clear();
        beratField.clear();
        layananCombo.getSelectionModel().selectFirst();
        pesanan = null;
        outputArea.clear();
        outputArea.appendText("Form berhasil dibersihkan. Silakan buat pesanan baru.\n");
    }

    private void tampilkanPeringatan(String pesan) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Peringatan");
        alert.setHeaderText("Data belum valid");
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    private void tampilkanPesan(String pesan) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
