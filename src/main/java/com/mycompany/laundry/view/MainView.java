package com.mycompany.laundry.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.NumberFormat;
import java.util.Locale;

public class MainView extends JFrame {
    private final JTextField namaField = new JTextField();
    private final JTextField teleponField = new JTextField();
    private final JComboBox<String> layananBox = new JComboBox<>(new String[]{
        "Cuci Kering", "Cuci Setrika", "Express"
    });
    private final JTextField beratField = new JTextField();
    private final JTextArea hasilArea = new JTextArea(9, 30);
    private final JButton hitungButton = new JButton("Hitung Total");
    private final JButton bayarButton = new JButton("Proses Pembayaran");
    private final JButton resetButton = new JButton("Reset Form");

    private static final Color NAVY = new Color(19,  40, 69);
    private static final Color TEAL = new Color(0, 150, 145);

    public MainView() {
        super("Sistem Manajemen Laundry");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(new Color(245, 248, 250));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(22, 28, 22, 28));
        JLabel title = new JLabel("LAUNDRY MANAGEMENT");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 23));
        JLabel subtitle = new JLabel("Sistem pencatatan pesanan dan pembayaran laundry");
        subtitle.setForeground(new Color(210, 225, 235));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel texts = new JPanel();
        texts.setOpaque(false);
        texts.setLayout(new BoxLayout(texts, BoxLayout.Y_AXIS));
        texts.add(title);
        texts.add(Box.createVerticalStrut(5));
        texts.add(subtitle);
        header.add(texts, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(22, 28, 22, 28));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0; c.gridy = 0; c.weightx = 1; c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(0, 0, 14, 0);
        JPanel form = card("DATA PESANAN");
        form.setLayout(new GridBagLayout());
        GridBagConstraints f = new GridBagConstraints();
        f.insets = new Insets(7, 8, 7, 8);
        f.fill = GridBagConstraints.HORIZONTAL;
        f.weightx = 0.35;
        addField(form, f, 0, "Nama pelanggan", namaField);
        addField(form, f, 1, "Nomor telepon", teleponField);
        addField(form, f, 2, "Jenis layanan", layananBox);
        addField(form, f, 3, "Berat cucian (Kg)", beratField);
        content.add(form, c);

        c.gridy++; c.insets = new Insets(0, 0, 14, 0);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actions.setOpaque(false);
        styleButton(hitungButton, TEAL, Color.WHITE);
        styleButton(bayarButton, NAVY, Color.WHITE);
        styleButton(resetButton, new Color(225, 233, 238), NAVY);
        actions.add(hitungButton); actions.add(bayarButton); actions.add(resetButton);
        content.add(actions, c);

        c.gridy++; c.weighty = 1; c.fill = GridBagConstraints.BOTH; c.insets = new Insets(0, 0, 0, 0);
        JPanel result = card("RINCIAN TRANSAKSI");
        result.setLayout(new BorderLayout());
        hasilArea.setEditable(false);
        hasilArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        hasilArea.setBackground(new Color(250, 252, 253));
        hasilArea.setBorder(new EmptyBorder(12, 12, 12, 12));
        hasilArea.setText("Rincian pesanan akan tampil di sini setelah kamu menekan Hitung Total.");
        result.add(new JScrollPane(hasilArea), BorderLayout.CENTER);
        content.add(result, c);

        add(content, BorderLayout.CENTER);
        bayarButton.setEnabled(false);
    }

    private JPanel card(String heading) {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 229, 234)),
            new EmptyBorder(14, 16, 16, 16)));
        return panel;
    }

    private void addField(JPanel panel, GridBagConstraints f, int row, String label, Component field) {
        f.gridy = row; f.gridx = 0; f.weightx = .35;
        JLabel l = new JLabel(label);
        l.setForeground(NAVY);
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        panel.add(l, f);
        f.gridx = 1; f.weightx = .65;
        if (field instanceof JTextField tf) {
            tf.setFont(new Font("SansSerif", Font.PLAIN, 14));
            tf.setPreferredSize(new Dimension(300, 34));
        }
        panel.add(field, f);
    }

    private void styleButton(JButton button, Color bg, Color fg) {
        button.setBackground(bg); button.setForeground(fg);
        button.setFocusPainted(false); button.setBorder(new EmptyBorder(10, 17, 10, 17));
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public String getNama() { return namaField.getText().trim(); }
    public String getTelepon() { return teleponField.getText().trim(); }
    public String getLayanan() { return (String) layananBox.getSelectedItem(); }
    public String getBerat() { return beratField.getText().trim(); }
    public JButton getHitungButton() { return hitungButton; }
    public JButton getBayarButton() { return bayarButton; }
    public JButton getResetButton() { return resetButton; }
    public void setHasil(String hasil) { hasilArea.setText(hasil); }
    public void setBayarEnabled(boolean enabled) { bayarButton.setEnabled(enabled); }
    public void resetForm() {
        namaField.setText(""); teleponField.setText(""); beratField.setText("");
        layananBox.setSelectedIndex(0);
        hasilArea.setText("Rincian pesanan akan tampil di sini setelah kamu menekan Hitung Total.");
        bayarButton.setEnabled(false);
    }
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Data tidak valid", JOptionPane.WARNING_MESSAGE);
    }
    public boolean confirmPayment(String total) {
        return JOptionPane.showConfirmDialog(this,
            "Lanjutkan pembayaran tunai sebesar " + total + "?",
            "Konfirmasi pembayaran", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }
}
