package Carwash.view;
import Carwash.model.Transaksi;
import Carwash.service.Data_store;
import javax.swing.table.DefaultTableModel;
public class riwayat extends javax.swing.JPanel {
    
    private DefaultTableModel model;
 

   public riwayat() {
    initComponents();
    
    txtCarinama.addKeyListener(
    new java.awt.event.KeyAdapter() {
        @Override
        public void keyReleased(
                java.awt.event.KeyEvent evt) {

            txtCariNamaKeyReleased(evt);
        }
    }
);
    
    btnTransaksi.addActionListener(
            this::btnTabTransaksiActionPerformed);

    btnCustomer.addActionListener(
            this::btnTabCustomerActionPerformed);

    btnLayanan.addActionListener(
            this::btnTabLayananActionPerformed);
    setupTable();
    loadData();
}
   private void loadData() {

    model.setRowCount(0);

    for (Transaksi t : Data_store.transaksis) {

        model.addRow(new Object[]{
            t.getTanggal(),
            t.getCustomer(),
            t.getLayanan(),
            "Rp " + (long)t.getTotal(),
            "Bayar"
        });

    }
}
   
   private void txtCariNamaKeyReleased(
        java.awt.event.KeyEvent evt) {

    String keyword =
            txtCarinama.getText().toLowerCase();

    model.setRowCount(0);

    for (Transaksi t : Data_store.transaksis) {

        if(t.getCustomer()
                .toLowerCase()
                .contains(keyword)) {

            model.addRow(new Object[]{
                t.getTanggal(),
                t.getCustomer(),
                t.getLayanan(),
                "Rp " + (long)t.getTotal(),
                "Bayar"
            });
        }
    }
}
   
   private void setupTable() {

    model = new DefaultTableModel();

    model.addColumn("TANGGAL");
    model.addColumn("CUSTOMER");
    model.addColumn("PAKET");
    model.addColumn("HARGA");
    model.addColumn("KET.");

    tblRiwayat.setModel(model);
}
   
   private void btnTabTransaksiActionPerformed(java.awt.event.ActionEvent evt) {

    javax.swing.JFrame frame =
            new javax.swing.JFrame("Transaksi");

    frame.setContentPane(new transaksi());
    frame.setSize(1200,700);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    java.awt.Window w =
            javax.swing.SwingUtilities.getWindowAncestor(this);

    if (w != null) {
        w.dispose();
    }
}
   
   private void btnTabCustomerActionPerformed(java.awt.event.ActionEvent evt) {

    javax.swing.JFrame frame =
            new javax.swing.JFrame("Customer");

    frame.setContentPane(new customer());
    frame.setSize(1200,700);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    java.awt.Window w =
            javax.swing.SwingUtilities.getWindowAncestor(this);

    if (w != null) {
        w.dispose();
    }
}
   
   private void btnTabLayananActionPerformed(java.awt.event.ActionEvent evt) {

    javax.swing.JFrame frame =
            new javax.swing.JFrame("Layanan");

    frame.setContentPane(new layanan());
    frame.setSize(1200,700);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    java.awt.Window w =
            javax.swing.SwingUtilities.getWindowAncestor(this);

    if (w != null) {
        w.dispose();
    }
}
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator3 = new javax.swing.JSeparator();
        jPanel1 = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        btnKeluar = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRiwayat = new javax.swing.JTable();
        txtCarinama = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        cmbFilterPaket = new javax.swing.JComboBox<>();
        btnTransaksi = new javax.swing.JButton();
        btnCustomer = new javax.swing.JButton();
        btnRiwayat = new javax.swing.JButton();
        btnLayanan = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(0, 0, 0));
        lblJudul.setText("Sistem Car Wash");

        jSeparator1.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator1.setForeground(new java.awt.Color(204, 204, 204));

        btnKeluar.setBackground(new java.awt.Color(255, 255, 255));
        btnKeluar.setForeground(new java.awt.Color(102, 102, 102));
        btnKeluar.setText("Keluar");

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));

        jSeparator4.setForeground(new java.awt.Color(204, 204, 204));

        tblRiwayat.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblRiwayat);

        txtCarinama.setBackground(new java.awt.Color(255, 255, 255));
        txtCarinama.setForeground(new java.awt.Color(153, 153, 153));
        txtCarinama.setText("Cari nama");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbFilterPaket.setBackground(new java.awt.Color(255, 255, 255));
        cmbFilterPaket.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbFilterPaket.addActionListener(this::cmbFilterPaketActionPerformed);

        btnTransaksi.setBackground(new java.awt.Color(255, 255, 255));
        btnTransaksi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTransaksi.setForeground(new java.awt.Color(102, 102, 102));
        btnTransaksi.setText("Transaksi");
        btnTransaksi.setBorder(null);

        btnCustomer.setBackground(new java.awt.Color(255, 255, 255));
        btnCustomer.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCustomer.setForeground(new java.awt.Color(102, 102, 102));
        btnCustomer.setText("Customer");
        btnCustomer.setBorder(null);

        btnRiwayat.setBackground(new java.awt.Color(255, 255, 255));
        btnRiwayat.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnRiwayat.setForeground(new java.awt.Color(0, 0, 0));
        btnRiwayat.setText("Riwayat");
        btnRiwayat.setBorder(null);
        btnRiwayat.addActionListener(this::btnRiwayatActionPerformed);

        btnLayanan.setBackground(new java.awt.Color(255, 255, 255));
        btnLayanan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnLayanan.setForeground(new java.awt.Color(0, 0, 0));
        btnLayanan.setText("Layanan");
        btnLayanan.setBorder(null);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jSeparator4, javax.swing.GroupLayout.DEFAULT_SIZE, 844, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblJudul)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKeluar)
                        .addGap(20, 20, 20))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(317, 317, 317)
                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtCarinama, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cmbFilterPaket, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnTransaksi)
                        .addGap(31, 31, 31)
                        .addComponent(btnCustomer)
                        .addGap(39, 39, 39)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnRiwayat))
                        .addGap(47, 47, 47)
                        .addComponent(btnLayanan)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJudul)
                    .addComponent(btnKeluar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTransaksi)
                    .addComponent(btnCustomer)
                    .addComponent(btnRiwayat)
                    .addComponent(btnLayanan))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbFilterPaket, javax.swing.GroupLayout.DEFAULT_SIZE, 41, Short.MAX_VALUE)
                    .addComponent(txtCarinama))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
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

    private void cmbFilterPaketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFilterPaketActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbFilterPaketActionPerformed

    private void btnRiwayatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRiwayatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnRiwayatActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCustomer;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnLayanan;
    private javax.swing.JButton btnRiwayat;
    private javax.swing.JButton btnTransaksi;
    private javax.swing.JComboBox<String> cmbFilterPaket;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JTable tblRiwayat;
    private javax.swing.JTextField txtCarinama;
    // End of variables declaration//GEN-END:variables
}
