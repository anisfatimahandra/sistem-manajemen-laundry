package com.mycompany.laundry.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MainView {
    private final BorderPane root = new BorderPane();
    private final Label namaInfo = new Label("-"), teleponInfo = new Label("-"),
            layananInfo = new Label("-"), beratInfo = new Label("-"),
            totalInfo = new Label("-");
    private final TextField namaField = new TextField(),
            teleponField = new TextField(), beratField = new TextField();
    private final ComboBox<String> layananBox = new ComboBox<>();
    private final TextArea outputArea = new TextArea();
    private final Label statusLabel = new Label("Lengkapi data pelanggan, lalu buat pesanan.");
    private final Button btnProses = new Button("Buat Pesanan"),
            btnReset = new Button("Reset Form"),
            btnData = new Button("Tampilkan Transaksi"),
            btnKartu = new Button("Tampilkan Kartu"),
            btnPaket = new Button("Daftar Paket"),
            btnLayanan = new Button("Proses Layanan"),
            btnBayar = new Button("Bayar & Simpan"),
            btnBersihkan = new Button("Bersihkan Output");

    public MainView() {
        root.setStyle("-fx-background-color:#F3F6FA;");
        Label brand = new Label("LAYANAN PERAWATAN PAKAIAN");
        brand.setStyle("-fx-text-fill:#A7F3D0;-fx-font-size:11px;-fx-font-weight:bold;");
        Label title = new Label("Sistem Manajemen Laundry");
        title.setStyle("-fx-text-fill:white;-fx-font-size:25px;-fx-font-weight:bold;");
        Label subtitle = new Label("Pengelolaan Data Pelanggan dan Transaksi Laundry");
        subtitle.setStyle("-fx-text-fill:#D1FAE5;-fx-font-size:12px;");
        VBox header = new VBox(7, brand, title, subtitle);
        header.setPadding(new Insets(24));
        header.setStyle("-fx-background-color:#14532D;-fx-background-radius:14;");

        VBox infoCard = buatKartu("INFORMASI PESANAN");
        GridPane info = new GridPane();
        info.setHgap(18); info.setVgap(12);
        tambahInfo(info,0,"Nama Pelanggan",namaInfo);
        tambahInfo(info,1,"Nomor Telepon",teleponInfo);
        tambahInfo(info,2,"Jenis Layanan",layananInfo);
        tambahInfo(info,3,"Berat Cucian",beratInfo);
        tambahInfo(info,4,"Total Pembayaran",totalInfo);
        infoCard.getChildren().add(info);

        VBox formCard = buatKartu("FORM INPUT PELANGGAN");
        namaField.setPromptText("Masukkan nama pelanggan");
        teleponField.setPromptText("Masukkan nomor telepon");
        beratField.setPromptText("Berat cucian dalam Kg");
        layananBox.getItems().addAll("Cuci Kering","Cuci Setrika","Express");
        layananBox.getSelectionModel().selectFirst();
        GridPane form = new GridPane();
        form.setHgap(15); form.setVgap(12);
        ColumnConstraints labels = new ColumnConstraints(135);
        ColumnConstraints inputs = new ColumnConstraints();
        inputs.setHgrow(Priority.ALWAYS);
        form.getColumnConstraints().addAll(labels,inputs);
        form.addRow(0,new Label("Nama Pelanggan:"),namaField);
        form.addRow(1,new Label("Nomor Telepon:"),teleponField);
        form.addRow(2,new Label("Jenis Layanan:"),layananBox);
        form.addRow(3,new Label("Berat Cucian:"),beratField);
        for (Control c : new Control[]{namaField,teleponField,layananBox,beratField}) {
            c.setMaxWidth(Double.MAX_VALUE); aturInput(c);
        }
        gayaUtama(btnProses);
        aturTombol(btnReset);
        statusLabel.setWrapText(true);
        statusLabel.setStyle("-fx-text-fill:#166534;-fx-background-color:#ECFDF5;-fx-background-radius:8;-fx-padding:9;");
        formCard.getChildren().addAll(form,new HBox(10,btnProses,btnReset),statusLabel);

        VBox actionCard = buatKartu("PENGELOLAAN LAUNDRY");
        FlowPane actions = new FlowPane(8,8);
        actions.getChildren().addAll(btnData,btnKartu,btnPaket,btnLayanan,btnBayar);
        for (Button b : new Button[]{btnData,btnKartu,btnPaket,btnLayanan,btnBayar,btnBersihkan}) aturTombol(b);
        actionCard.getChildren().add(actions);

        VBox outputCard = buatKartu("OUTPUT PROGRAM");
        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(9);
        outputArea.setPromptText("Informasi pesanan dan transaksi akan ditampilkan di sini...");
        outputArea.setStyle("-fx-control-inner-background:#F8FAFC;-fx-border-color:#E2E8F0;-fx-border-radius:8;-fx-background-radius:8;");
        outputCard.getChildren().addAll(outputArea,btnBersihkan);

        VBox content = new VBox(16,header,infoCard,formCard,actionCard,outputCard);
        content.setPadding(new Insets(22)); content.setMaxWidth(1000);
        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true); scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle("-fx-background:#F3F6FA;-fx-background-color:#F3F6FA;");
        root.setCenter(scroll);
        appendOutput("Selamat datang di Sistem Manajemen Laundry.\nIsi data pelanggan, lalu klik Buat Pesanan.\n");
    }

    private VBox buatKartu(String judul) {
        VBox card = new VBox(14); card.setPadding(new Insets(18));
        card.setStyle("-fx-background-color:white;-fx-background-radius:14;-fx-border-color:#E2E8F0;-fx-border-radius:14;-fx-effect:dropshadow(gaussian,rgba(15,23,42,0.06),10,0,0,3);");
        Label h = new Label(judul); h.setStyle("-fx-text-fill:#14532D;-fx-font-size:14px;-fx-font-weight:bold;");
        card.getChildren().add(h); return card;
    }
    private void tambahInfo(GridPane g,int r,String t,Label v) {
        Label l = new Label(t); l.setStyle("-fx-text-fill:#64748B;-fx-font-weight:bold;");
        v.setStyle("-fx-text-fill:#14532D;-fx-font-weight:bold;"); g.addRow(r,l,v);
    }
    private void aturInput(Control c) {
        c.setStyle("-fx-background-color:#F8FAFC;-fx-border-color:#CBD5E1;-fx-border-radius:8;-fx-background-radius:8;-fx-padding:8;");
    }
    private void aturTombol(Button b) {
        b.setStyle("-fx-background-color:#EAF5EC;-fx-text-fill:#14532D;-fx-font-weight:bold;-fx-background-radius:8;-fx-padding:9 14;");
    }
    private void gayaUtama(Button b) {
        b.setStyle("-fx-background-color:#15803D;-fx-text-fill:white;-fx-font-weight:bold;-fx-background-radius:8;-fx-padding:9 18;");
    }

    public Parent getRoot(){return root;}
    public String getNamaInput(){return namaField.getText();}
    public String getTeleponInput(){return teleponField.getText();}
    public String getBeratInput(){return beratField.getText();}
    public String getLayananInput(){return layananBox.getValue();}
    public void tampilkanInformasi(String n,String t,String l,double b,double total) {
        namaInfo.setText(n); teleponInfo.setText(t); layananInfo.setText(l);
        beratInfo.setText(b+" Kg"); totalInfo.setText("Rp"+total);
    }
    public void setStatus(String s){statusLabel.setText(s);}
    public void appendOutput(String s){outputArea.appendText(s);}
    public void clearOutput(){outputArea.clear();}
    public void clearForm(){
        namaField.clear(); teleponField.clear(); beratField.clear(); layananBox.getSelectionModel().selectFirst();
    }
    public void resetInfo(){
        namaInfo.setText("-"); teleponInfo.setText("-"); layananInfo.setText("-"); beratInfo.setText("-"); totalInfo.setText("-");
    }
    public Button getBtnProses(){return btnProses;}
    public Button getBtnReset(){return btnReset;}
    public Button getBtnData(){return btnData;}
    public Button getBtnKartu(){return btnKartu;}
    public Button getBtnPaket(){return btnPaket;}
    public Button getBtnLayanan(){return btnLayanan;}
    public Button getBtnBayar(){return btnBayar;}
    public Button getBtnBersihkan(){return btnBersihkan;}
    public void alert(Alert.AlertType type,String title,String message){
        Alert a=new Alert(type); a.setTitle(title); a.setHeaderText(null); a.setContentText(message); a.showAndWait();
    }
}
