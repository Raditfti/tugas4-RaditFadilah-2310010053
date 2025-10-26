package com.radit;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FrmPenghitungHari frm = new FrmPenghitungHari();
            frm.setVisible(true);
        });
    }
}
