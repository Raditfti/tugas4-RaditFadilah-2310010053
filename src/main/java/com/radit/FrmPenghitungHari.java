package com.radit;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.*;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Locale;

public class FrmPenghitungHari extends JFrame {
    private JComboBox<String> cbBulan;
    private JSpinner spTahun;
    private JButton btnHitung, btnReset;
    private JTextArea txtHasil;

    private JSpinner spDate1, spDate2;
    private JButton btnSelisih;

    public FrmPenghitungHari() {
        initUI();
    }

    private void initUI() {
        setTitle("Aplikasi Penghitungan Hari - Radit");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JPanel content = new JPanel(new GridBagLayout());
        content.setBorder(new EmptyBorder(12,12,12,12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.BOTH;

        // Title
        JLabel lblTitle = new JLabel("Aplikasi Penghitungan Hari", JLabel.CENTER);
        lblTitle.setFont(lblTitle.getFont().deriveFont(Font.BOLD, 20f));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3; gbc.weightx = 1.0; gbc.weighty = 0.0;
        content.add(lblTitle, gbc);

        // Panel 1 - Hitung Hari per Bulan
        JPanel panel1 = new JPanel(new GridBagLayout());
        panel1.setBorder(BorderFactory.createTitledBorder("Hitung Jumlah Hari per Bulan"));
        GridBagConstraints p = new GridBagConstraints();
        p.insets = new Insets(6,6,6,6);
        p.anchor = GridBagConstraints.WEST;

        p.gridx = 0; p.gridy = 0;
        panel1.add(new JLabel("Bulan:"), p);
        p.gridx = 1;
        cbBulan = new JComboBox<>(new String[]{
            "Januari","Februari","Maret","April","Mei","Juni",
            "Juli","Agustus","September","Oktober","November","Desember"
        });
        cbBulan.setPreferredSize(new Dimension(160, 26));
        panel1.add(cbBulan, p);

        p.gridx = 0; p.gridy = 1;
        panel1.add(new JLabel("Tahun:"), p);
        p.gridx = 1;
        spTahun = new JSpinner(new SpinnerNumberModel(2025, 1, 9999, 1));
        spTahun.setPreferredSize(new Dimension(160, 26));
        panel1.add(spTahun, p);

        p.gridx = 0; p.gridy = 2;
        btnHitung = new JButton("Hitung Hari");
        panel1.add(btnHitung, p);
        p.gridx = 1;
        btnReset = new JButton("Reset");
        panel1.add(btnReset, p);

        // Panel 2 - Selisih Hari
        JPanel panel2 = new JPanel(new GridBagLayout());
        panel2.setBorder(BorderFactory.createTitledBorder("Hitung Selisih Hari antara Dua Tanggal"));
        GridBagConstraints q = new GridBagConstraints();
        q.insets = new Insets(6,6,6,6);
        q.anchor = GridBagConstraints.WEST;

        q.gridx = 0; q.gridy = 0;
        panel2.add(new JLabel("Tanggal 1:"), q);
        q.gridx = 1;
        spDate1 = new JSpinner(new SpinnerDateModel());
        spDate1.setEditor(new JSpinner.DateEditor(spDate1, "yyyy-MM-dd"));
        spDate1.setPreferredSize(new Dimension(160,26));
        panel2.add(spDate1, q);

        q.gridx = 0; q.gridy = 1;
        panel2.add(new JLabel("Tanggal 2:"), q);
        q.gridx = 1;
        spDate2 = new JSpinner(new SpinnerDateModel());
        spDate2.setEditor(new JSpinner.DateEditor(spDate2, "yyyy-MM-dd"));
        spDate2.setPreferredSize(new Dimension(160,26));
        panel2.add(spDate2, q);

        q.gridx = 0; q.gridy = 2;
        btnSelisih = new JButton("Hitung Selisih Hari");
        panel2.add(btnSelisih, q);

        // Text area for results
        txtHasil = new JTextArea();
        txtHasil.setEditable(false);
        txtHasil.setLineWrap(true);
        txtHasil.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(txtHasil);
        scroll.setPreferredSize(new Dimension(400, 200));

        // Layout placement
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; gbc.weightx = 0.5; gbc.weighty = 0.0;
        content.add(panel1, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.gridwidth = 1; gbc.weightx = 0.5;
        content.add(panel2, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; gbc.weighty = 1.0; gbc.fill = GridBagConstraints.BOTH;
        content.add(scroll, gbc);

        setContentPane(content);

        // Event handlers
        btnHitung.addActionListener(e -> hitungHari());
        btnReset.addActionListener(e -> txtHasil.setText(""));
        btnSelisih.addActionListener(e -> hitungSelisih());
    }

    private void hitungHari() {
        try {
            int bulan = cbBulan.getSelectedIndex() + 1;
            int tahun = (int) spTahun.getValue();
            LocalDate first = LocalDate.of(tahun, bulan, 1);
            int jumlahHari = first.lengthOfMonth();
            LocalDate last = first.withDayOfMonth(jumlahHari);

            String res = String.format("Bulan: %s %d\nJumlah hari: %d\nHari pertama: %s\nHari terakhir: %s",
                    cbBulan.getSelectedItem(), tahun, jumlahHari,
                    capitalize(first.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.forLanguageTag("id"))),
                    capitalize(last.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.forLanguageTag("id")))
            );
            txtHasil.setText(res);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hitungSelisih() {
        try {
            Date d1 = (Date) spDate1.getValue();
            Date d2 = (Date) spDate2.getValue();
            LocalDate ld1 = d1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate ld2 = d2.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            long days = ChronoUnit.DAYS.between(ld1, ld2);
            String res = String.format("Tanggal 1: %s\nTanggal 2: %s\nSelisih absolut: %d hari",
                    ld1.toString(), ld2.toString(), Math.abs(days));
            txtHasil.setText(res);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0,1).toUpperCase() + s.substring(1);
    }
}
