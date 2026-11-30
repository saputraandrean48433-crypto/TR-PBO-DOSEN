package Carwash.view;
import Carwash.model.Layanan;
import Carwash.service.Data_store;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class layanan extends javax.swing.JPanel {

    private DefaultTableModel model;
   
    public layanan() {
        initComponents();
        setupTable();
      
    btnTambah.addActionListener(
            this::btnTambahActionPerformed);

    btnTransaksi.addActionListener(
            this::btnTabTransaksiActionPerformed);

    btnCustomer.addActionListener(
            this::btnTabCustomerActionPerformed);

    btnRiwayat.addActionListener(
            this::btnTabRiwayatActionPerformed);

    btnUbah.setPreferredSize(
            new java.awt.Dimension(75, 30));

    btnUbah.setMinimumSize(
            new java.awt.Dimension(75, 30));

    setupTable();
    loadData();
}
    
    private void btnTabTransaksiActionPerformed(
        java.awt.event.ActionEvent evt) {

    JFrame frame = new JFrame("Transaksi");

    frame.setContentPane(new transaksi());
    frame.setSize(1200,700);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    java.awt.Window w =
            SwingUtilities.getWindowAncestor(this);

    if (w != null) {
        w.dispose();
    }
}
    
    private void btnTabCustomerActionPerformed(
        java.awt.event.ActionEvent evt) {

    JFrame frame = new JFrame("Customer");

    frame.setContentPane(new customer());
    frame.setSize(1200,700);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    java.awt.Window w =
            SwingUtilities.getWindowAncestor(this);

    if (w != null) {
        w.dispose();
    }
}
    
    private void btnTabRiwayatActionPerformed(
        java.awt.event.ActionEvent evt) {

    JFrame frame = new JFrame("Riwayat");

    frame.setContentPane(new riwayat());
    frame.setSize(1200,700);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    java.awt.Window w =
            SwingUtilities.getWindowAncestor(this);

    if (w != null) {
        w.dispose();
    }
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jSeparator7 = new javax.swing.JSeparator();
        jSeparator8 = new javax.swing.JSeparator();
        jSeparator9 = new javax.swing.JSeparator();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jButton1 = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator10 = new javax.swing.JSeparator();
        btnUbah = new javax.swing.JButton();
        btnTambah = new javax.swing.JButton();
        jSeparator11 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLayanan = new javax.swing.JTable();
        btnTransaksi = new javax.swing.JButton();
        btnCustomer = new javax.swing.JButton();
        btnRiwayat = new javax.swing.JButton();
        btnLayanan = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Sistem Car Wash");

        jSeparator1.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator1.setForeground(new java.awt.Color(204, 204, 204));

        jButton1.setText("Keluar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jSeparator2.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator2.setForeground(new java.awt.Color(204, 204, 204));

        jSeparator10.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator10.setForeground(new java.awt.Color(0, 0, 0));

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(this::btnUbahActionPerformed);

        btnTambah.setBackground(new java.awt.Color(0, 0, 0));
        btnTambah.setText("Tambah");

        jSeparator11.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator11.setForeground(new java.awt.Color(204, 204, 204));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setForeground(new java.awt.Color(255, 255, 255));

        tblLayanan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblLayanan);

        btnTransaksi.setBackground(new java.awt.Color(255, 255, 255));
        btnTransaksi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTransaksi.setForeground(new java.awt.Color(153, 153, 153));
        btnTransaksi.setText("Transaksi");
        btnTransaksi.setBorder(null);

        btnCustomer.setBackground(new java.awt.Color(255, 255, 255));
        btnCustomer.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCustomer.setForeground(new java.awt.Color(153, 153, 153));
        btnCustomer.setText("Customer");
        btnCustomer.setBorder(null);

        btnRiwayat.setBackground(new java.awt.Color(255, 255, 255));
        btnRiwayat.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnRiwayat.setForeground(new java.awt.Color(153, 153, 153));
        btnRiwayat.setText("Riwayat");
        btnRiwayat.setBorder(null);
        btnRiwayat.addActionListener(this::btnRiwayatActionPerformed);

        btnLayanan.setBackground(new java.awt.Color(255, 255, 255));
        btnLayanan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnLayanan.setForeground(new java.awt.Color(51, 51, 51));
        btnLayanan.setText("Layanan");
        btnLayanan.setBorder(null);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addComponent(jSeparator2)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton1))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnTambah)
                                .addGap(17, 17, 17))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator10, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnTransaksi)
                                .addGap(29, 29, 29)
                                .addComponent(btnCustomer)
                                .addGap(39, 39, 39)
                                .addComponent(btnRiwayat)
                                .addGap(38, 38, 38)
                                .addComponent(btnLayanan)))
                        .addGap(0, 459, Short.MAX_VALUE)))
                .addContainerGap())
            .addComponent(jScrollPane1)
            .addComponent(jSeparator11)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTransaksi)
                    .addComponent(btnCustomer)
                    .addComponent(btnRiwayat)
                    .addComponent(btnLayanan))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator10, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnUbah, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnTambah))
                .addGap(8, 8, 8)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(jSeparator11, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(178, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        int row = tblLayanan.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih layanan di tabel dulu!");
            return;
        }
        Layanan l = Data_store.layanans.get(row);

        JTextField txtNama = new JTextField(l.getNama());
        JTextField txtHarga = new JTextField(String.valueOf((long) l.getHarga()));

        if (!tampilForm("Ubah Layanan", txtNama, txtHarga)) return;

        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong!");
            return;
        }
        try {
            double harga = Double.parseDouble(txtHarga.getText().trim());
            if (harga <= 0) throw new NumberFormatException();

            l.setNama(nama);
            l.setHarga(harga);
            loadData();
            JOptionPane.showMessageDialog(this, "Layanan berhasil diubah!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka lebih dari 0!");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        java.awt.Window w = SwingUtilities.getWindowAncestor(this);
        if (w != null) w.dispose();
        new transaksi().setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnRiwayatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRiwayatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnRiwayatActionPerformed
    
    private void setupTable() {
        model = new DefaultTableModel(new Object[]{"NAMA PAKET", "HARGA"}, 0) {
            @Override

            public boolean isCellEditable(int row, int col) { return false; }
        };
        tblLayanan.setModel(model);
        tblLayanan.setRowHeight(45);
        tblLayanan.setShowGrid(false);
        tblLayanan.setIntercellSpacing(new java.awt.Dimension(0, 0));
        tblLayanan.setBackground(java.awt.Color.WHITE);

        jScrollPane1.getViewport().setBackground(java.awt.Color.WHITE);
        jScrollPane1.setBorder(null);

        javax.swing.table.JTableHeader h = tblLayanan.getTableHeader();
        h.setBackground(new java.awt.Color(204, 204, 204));
        h.setFont(h.getFont().deriveFont(java.awt.Font.PLAIN));

        javax.swing.table.DefaultTableCellRenderer kanan = new javax.swing.table.DefaultTableCellRenderer();
        kanan.setHorizontalAlignment(SwingConstants.RIGHT);
        tblLayanan.getColumnModel().getColumn(1).setCellRenderer(kanan);
    }

    public void loadData() {
        model.setRowCount(0);
        for (Layanan l : Data_store.layanans) {
            model.addRow(new Object[]{ l.getNama(), formatRupiah(l.getHarga()) });
        }
    }

    private String formatRupiah(double angka) {
        return "Rp " + String.format(Locale.US, "%,.0f", angka).replace(',', '.');
    }

    private boolean tampilForm(String judul, JTextField txtNama, JTextField txtHarga) {
        JPanel panel = new JPanel(new java.awt.GridLayout(0, 1, 5, 5));
        panel.add(new JLabel("Nama Paket:"));
        panel.add(txtNama);
        panel.add(new JLabel("Harga (angka saja):"));
        panel.add(txtHarga);

        int pilihan = JOptionPane.showConfirmDialog(this, panel, judul,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        return pilihan == JOptionPane.OK_OPTION;
    }

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {
        JTextField txtNama = new JTextField();
        JTextField txtHarga = new JTextField();

        if (!tampilForm("Tambah Layanan", txtNama, txtHarga)) return;

        String nama = txtNama.getText().trim();
        if (nama.isEmpty() || txtHarga.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data tidak boleh kosong!");
            return;
        }
        try {
            double harga = Double.parseDouble(txtHarga.getText().trim());
            if (harga <= 0) throw new NumberFormatException();

            String id = String.format("L%03d", Data_store.layanans.size() + 1);
            Data_store.layanans.add(new Layanan(id, nama, harga));
            loadData();
            JOptionPane.showMessageDialog(this, "Layanan berhasil ditambah!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka lebih dari 0!");
        }
    }
    
       public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Test Layanan");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new layanan());
            frame.setSize(900, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCustomer;
    private javax.swing.JButton btnLayanan;
    private javax.swing.JButton btnRiwayat;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnTransaksi;
    private javax.swing.JButton btnUbah;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator10;
    private javax.swing.JSeparator jSeparator11;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JTable tblLayanan;
    // End of variables declaration//GEN-END:variables
}
