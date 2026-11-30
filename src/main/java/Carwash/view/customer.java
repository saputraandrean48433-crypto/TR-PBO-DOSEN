package Carwash.view;

import Carwash.model.Customer;
import Carwash.service.Data_store;
import javax.swing.table.DefaultTableModel;
import javax.swing.JFrame;

public class customer extends javax.swing.JPanel {

    private DefaultTableModel model;

    public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(() -> {
        JFrame frame = new JFrame("Customer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new customer());
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    });
}
    public customer() {
        initComponents();
        
    btnHapus.addActionListener(
            this::btnHapusActionPerformed);

    btnUbah.addActionListener(
            this::btnUbahActionPerformed);

    btnTabTransaksi.addActionListener(
            this::btnTabTransaksiActionPerformed);

    btnTabRiwayat.addActionListener(
            this::btnTabRiwayatActionPerformed);

    btnTabLayanan.addActionListener(
            this::btnTabLayananActionPerformed);
        setupTable();
        loadData();
    }
    
    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {

    int row = tblCustomer.getSelectedRow();

    if(row != -1){

        Data_store.customers.remove(row);

        loadData();
    }
}
    
    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {

    int row = tblCustomer.getSelectedRow();

    if(row != -1){

        Customer c = Data_store.customers.get(row);

        c.setStatus("Aktif");

        loadData();
    }
}
    
    private void txtCariNamaKeyReleased(
        java.awt.event.KeyEvent evt) {

    String keyword =
            txtCarinama.getText().toLowerCase();

    model.setRowCount(0);

    for(Customer c : Data_store.customers){

        if(c.getNama()
                .toLowerCase()
                .contains(keyword)){

            model.addRow(new Object[]{
                c.getNama(),
                c.getNoHp(),
                c.getCuci(),
                c.getStatus()
            });
        }
    }
}
    
    
    private void btnTabTransaksiActionPerformed(java.awt.event.ActionEvent evt) {

    javax.swing.JFrame frame = new javax.swing.JFrame("Transaksi");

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
    
    private void btnTabRiwayatActionPerformed(java.awt.event.ActionEvent evt) {

    javax.swing.JFrame frame = new javax.swing.JFrame("Riwayat");

    frame.setContentPane(new riwayat());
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

    javax.swing.JFrame frame = new javax.swing.JFrame("Layanan");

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
    
    
      private void setupTable() {

        model = new DefaultTableModel();

        model.addColumn("Nama");
        model.addColumn("No HP");
        model.addColumn("Cuci");
        model.addColumn("Status");

        tblCustomer.setModel(model);
    }
      
       private void loadData() {

        model.setRowCount(0);

        for (Customer c : Data_store.customers) {

            model.addRow(new Object[]{
                c.getNama(),
                c.getNoHp(),
                c.getCuci(),
                c.getStatus()
            });

        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator4 = new javax.swing.JSeparator();
        jPanel1 = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        btnKeluar = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        btnTabTransaksi = new javax.swing.JButton();
        btnTabCustomer = new javax.swing.JButton();
        btnTabRiwayat = new javax.swing.JButton();
        btnTabLayanan = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        txtCarinama = new javax.swing.JTextField();
        btnHapus = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnTambah = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCustomer = new javax.swing.JTable();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        lblJudul.setBackground(new java.awt.Color(0, 0, 0));
        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblJudul.setForeground(new java.awt.Color(0, 0, 0));
        lblJudul.setText("Sistem Car Wash");

        btnKeluar.setBackground(new java.awt.Color(255, 255, 255));
        btnKeluar.setForeground(new java.awt.Color(102, 102, 102));
        btnKeluar.setText("Keluar");

        jSeparator1.setForeground(new java.awt.Color(204, 204, 204));

        btnTabTransaksi.setBackground(new java.awt.Color(255, 255, 255));
        btnTabTransaksi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTabTransaksi.setForeground(new java.awt.Color(153, 153, 153));
        btnTabTransaksi.setText("Transaksi");
        btnTabTransaksi.setBorder(null);

        btnTabCustomer.setBackground(new java.awt.Color(255, 255, 255));
        btnTabCustomer.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnTabCustomer.setForeground(new java.awt.Color(0, 0, 0));
        btnTabCustomer.setText("Customer");
        btnTabCustomer.setBorder(null);

        btnTabRiwayat.setBackground(new java.awt.Color(255, 255, 255));
        btnTabRiwayat.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTabRiwayat.setForeground(new java.awt.Color(153, 153, 153));
        btnTabRiwayat.setText("Riwayat");
        btnTabRiwayat.setBorder(null);

        btnTabLayanan.setBackground(new java.awt.Color(255, 255, 255));
        btnTabLayanan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTabLayanan.setForeground(new java.awt.Color(153, 153, 153));
        btnTabLayanan.setText("Layanan");
        btnTabLayanan.setBorder(null);

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));

        jSeparator3.setForeground(new java.awt.Color(204, 204, 204));

        txtCarinama.setBackground(new java.awt.Color(255, 255, 255));
        txtCarinama.setText("Cari nama");

        btnHapus.setBackground(new java.awt.Color(255, 255, 255));
        btnHapus.setForeground(new java.awt.Color(0, 0, 0));
        btnHapus.setText("Hapus");

        btnUbah.setBackground(new java.awt.Color(255, 255, 255));
        btnUbah.setForeground(new java.awt.Color(0, 0, 0));
        btnUbah.setText("Ubah");

        btnTambah.setBackground(new java.awt.Color(0, 0, 0));
        btnTambah.setForeground(new java.awt.Color(255, 255, 255));
        btnTambah.setText("Tambah");
        btnTambah.addActionListener(this::btnTambahActionPerformed);

        tblCustomer.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nama", "No Hp", "Cuci", "Status"
            }
        ));
        jScrollPane1.setViewportView(tblCustomer);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addComponent(jSeparator3)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKeluar)
                        .addGap(17, 17, 17))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnTabTransaksi)
                        .addGap(30, 30, 30)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jSeparator2)
                            .addComponent(btnTabCustomer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(32, 32, 32)
                        .addComponent(btnTabRiwayat)
                        .addGap(40, 40, 40)
                        .addComponent(btnTabLayanan)
                        .addContainerGap(391, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtCarinama, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnHapus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUbah)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnTambah)
                        .addGap(28, 28, 28))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJudul)
                    .addComponent(btnKeluar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTabTransaksi)
                    .addComponent(btnTabCustomer)
                    .addComponent(btnTabRiwayat)
                    .addComponent(btnTabLayanan))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCarinama, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnTambah))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(126, Short.MAX_VALUE))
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

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        Data_store.customers.add(
        new Customer(
            "Customer Baru",
            "08123456789",
            "0",
            "Aktif"
        )
    );

    loadData();

    }//GEN-LAST:event_btnTambahActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnTabCustomer;
    private javax.swing.JButton btnTabLayanan;
    private javax.swing.JButton btnTabRiwayat;
    private javax.swing.JButton btnTabTransaksi;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JTable tblCustomer;
    private javax.swing.JTextField txtCarinama;
    // End of variables declaration//GEN-END:variables
}
