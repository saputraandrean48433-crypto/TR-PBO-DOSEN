package Carwash.view;
import Carwash.model.Customer;
import Carwash.model.Layanan;
import Carwash.service.Data_store;
import Carwash.model.Transaksi;
import javax.swing.JOptionPane;
import Carwash.model.Customer;
import Carwash.service.CsvService;
import java.util.List;
public class transaksi extends javax.swing.JPanel {

  
    public transaksi() {
    initComponents();
    
    btnCustomer.addActionListener(
        this::btnCustomerActionPerformed
    );

    btnRiwayat.addActionListener(
        this::btnRiwayatActionPerformed
    );

    jButton1.addActionListener(
        this::btnLayananActionPerformed
    );
    
    loadCustomer();
    loadLayanan();
    
    cmbPaketLayanan.addActionListener(e -> tampilRingkasan());
    
    txtTanggal.setText(
    java.time.LocalDate.now()
    .format(
     java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
    )
  );
}

   private void tampilRingkasan() {
   int index = cmbPaketLayanan.getSelectedIndex();
    if(index >= 0){

        Layanan l = Data_store.layanans.get(index);

        lblNamaPaket.setText(l.getNama());

        lblNominalHarga.setText(
                "Rp " + (long) l.getHarga()
        );

        lblNominalTotal.setText(
                "Rp " + (long) l.getHarga()
        );
    }
}
    
private void loadCustomer() {
    cmbCustomer.removeAllItems();

    List<String[]> data =
            CsvService.read("pelanggan.csv");

    for (String[] row : data) {

        // Lewati header CSV
        if (row.length < 2 ||
                row[0].equalsIgnoreCase("id_pelanggan")) {
            continue;
        }

        String namaCustomer = row[1].trim();

        if (!namaCustomer.isEmpty()) {
            cmbCustomer.addItem(namaCustomer);
        }
    }

    if (cmbCustomer.getItemCount() == 0) {
        cmbCustomer.addItem("Belum ada customer");
    }
}

    private void btnCustomerActionPerformed(java.awt.event.ActionEvent evt) {

    javax.swing.JFrame frame = new javax.swing.JFrame("Customer");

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
    
    private void btnLayananActionPerformed(java.awt.event.ActionEvent evt) {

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
    private void btnRiwayatActionPerformed(java.awt.event.ActionEvent evt) {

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
    
    private void loadLayanan() {
    cmbPaketLayanan.removeAllItems();
    for(Layanan l : Data_store.layanans){
        cmbPaketLayanan.addItem(l.getNama());
    }
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSeparator2 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jSeparator6 = new javax.swing.JSeparator();
        jSeparator7 = new javax.swing.JSeparator();
        jLabel12 = new javax.swing.JLabel();
        panelSistemCarWash = new javax.swing.JPanel();
        labelSistemCarWash = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        javax.swing.JButton btnKeluar = new javax.swing.JButton();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator8 = new javax.swing.JSeparator();
        lblCustomer = new javax.swing.JLabel();
        lblPaketLayanan = new javax.swing.JLabel();
        lblTanggal = new javax.swing.JLabel();
        cmbCustomer = new javax.swing.JComboBox<>();
        cmbPaketLayanan = new javax.swing.JComboBox<>();
        txtTanggal = new javax.swing.JTextField();
        panelJumlahCuci = new javax.swing.JPanel();
        lblJumlahCuci = new javax.swing.JLabel();
        lblNominalCuci = new javax.swing.JLabel();
        lblProgesCuci = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        lblInfoPromo = new javax.swing.JLabel();
        lblTotalCuci = new javax.swing.JLabel();
        panelRingkasan = new javax.swing.JPanel();
        lblJudulRingkasan = new javax.swing.JLabel();
        lblPaket = new javax.swing.JLabel();
        lblHarga = new javax.swing.JLabel();
        lblPromo = new javax.swing.JLabel();
        lblNamaPaket = new javax.swing.JLabel();
        lblNominalHarga = new javax.swing.JLabel();
        lblStatusPromo = new javax.swing.JLabel();
        jSeparator9 = new javax.swing.JSeparator();
        lblTotal = new javax.swing.JLabel();
        lblNominalTotal = new javax.swing.JLabel();
        btnSimpanTransaksi = new javax.swing.JButton();
        btnBatal = new javax.swing.JButton();
        panelAturanPromo = new javax.swing.JPanel();
        lblAturanPromo = new javax.swing.JLabel();
        lblKeteranganPromo = new javax.swing.JLabel();
        lblPetugas = new javax.swing.JLabel();
        btnTransaksi = new javax.swing.JButton();
        btnCustomer = new javax.swing.JButton();
        btnRiwayat = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        jLabel12.setText("Total");

        panelSistemCarWash.setBackground(new java.awt.Color(255, 255, 255));

        labelSistemCarWash.setBackground(new java.awt.Color(0, 0, 0));
        labelSistemCarWash.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        labelSistemCarWash.setText("Sistem Car Wash");

        jSeparator1.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator1.setForeground(new java.awt.Color(204, 204, 204));

        btnKeluar.setText("Keluar");

        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));

        jSeparator8.setForeground(new java.awt.Color(204, 204, 204));

        lblCustomer.setForeground(new java.awt.Color(102, 102, 102));
        lblCustomer.setText("Customer");

        lblPaketLayanan.setForeground(new java.awt.Color(102, 102, 102));
        lblPaketLayanan.setText("Paket Layanan");

        lblTanggal.setForeground(new java.awt.Color(102, 102, 102));
        lblTanggal.setText("Tanggal");

        cmbCustomer.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbPaketLayanan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        txtTanggal.setText("jTextField1");

        panelJumlahCuci.setBackground(new java.awt.Color(255, 255, 255));
        panelJumlahCuci.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        lblJumlahCuci.setForeground(new java.awt.Color(102, 102, 102));
        lblJumlahCuci.setText("Jumlah Cuci");

        lblNominalCuci.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNominalCuci.setText("Rp 0");

        lblProgesCuci.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblProgesCuci.setText("10 Dari 10");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 45, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 66, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 60, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        lblInfoPromo.setForeground(new java.awt.Color(102, 102, 102));
        lblInfoPromo.setText("Promo: 10x cuci, 1x gratis");

        lblTotalCuci.setForeground(new java.awt.Color(102, 102, 102));
        lblTotalCuci.setText("Total");

        javax.swing.GroupLayout panelJumlahCuciLayout = new javax.swing.GroupLayout(panelJumlahCuci);
        panelJumlahCuci.setLayout(panelJumlahCuciLayout);
        panelJumlahCuciLayout.setHorizontalGroup(
            panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelJumlahCuciLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelJumlahCuciLayout.createSequentialGroup()
                        .addGap(0, 59, Short.MAX_VALUE)
                        .addGroup(panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(panelJumlahCuciLayout.createSequentialGroup()
                                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelJumlahCuciLayout.createSequentialGroup()
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(108, 108, 108)))
                        .addGap(90, 90, 90)
                        .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelJumlahCuciLayout.createSequentialGroup()
                        .addGroup(panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelJumlahCuciLayout.createSequentialGroup()
                                .addComponent(lblJumlahCuci)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblTotalCuci))
                            .addGroup(panelJumlahCuciLayout.createSequentialGroup()
                                .addComponent(lblProgesCuci)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblNominalCuci)))
                        .addGap(16, 16, 16))
                    .addGroup(panelJumlahCuciLayout.createSequentialGroup()
                        .addComponent(lblInfoPromo)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        panelJumlahCuciLayout.setVerticalGroup(
            panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelJumlahCuciLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJumlahCuci)
                    .addComponent(lblTotalCuci))
                .addGap(3, 3, 3)
                .addGroup(panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblProgesCuci)
                    .addComponent(lblNominalCuci))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(39, 39, 39)
                .addComponent(lblInfoPromo)
                .addGap(47, 47, 47)
                .addGroup(panelJumlahCuciLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panelRingkasan.setBackground(new java.awt.Color(255, 255, 255));
        panelRingkasan.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        lblJudulRingkasan.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        lblJudulRingkasan.setForeground(new java.awt.Color(153, 153, 153));
        lblJudulRingkasan.setText("RINGKASAN");

        lblPaket.setForeground(new java.awt.Color(102, 102, 102));
        lblPaket.setText("Paket");

        lblHarga.setForeground(new java.awt.Color(102, 102, 102));
        lblHarga.setText("Harga");

        lblPromo.setForeground(new java.awt.Color(102, 102, 102));
        lblPromo.setText("Promo");

        lblNamaPaket.setForeground(new java.awt.Color(102, 102, 102));
        lblNamaPaket.setText("Cuci biasa");

        lblNominalHarga.setForeground(new java.awt.Color(102, 102, 102));
        lblNominalHarga.setText("Rp 35.000");

        lblStatusPromo.setForeground(new java.awt.Color(102, 102, 102));
        lblStatusPromo.setText("Gratis");

        jSeparator9.setForeground(new java.awt.Color(204, 204, 204));

        lblTotal.setText("Total");

        lblNominalTotal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblNominalTotal.setText("Rp 0");

        javax.swing.GroupLayout panelRingkasanLayout = new javax.swing.GroupLayout(panelRingkasan);
        panelRingkasan.setLayout(panelRingkasanLayout);
        panelRingkasanLayout.setHorizontalGroup(
            panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRingkasanLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelRingkasanLayout.createSequentialGroup()
                        .addComponent(jSeparator9)
                        .addContainerGap())
                    .addGroup(panelRingkasanLayout.createSequentialGroup()
                        .addGroup(panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelRingkasanLayout.createSequentialGroup()
                                .addComponent(lblPaket)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblNamaPaket))
                            .addGroup(panelRingkasanLayout.createSequentialGroup()
                                .addGroup(panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblHarga)
                                    .addComponent(lblJudulRingkasan)
                                    .addComponent(lblPromo))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNominalHarga, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblStatusPromo, javax.swing.GroupLayout.Alignment.TRAILING))))
                        .addGap(23, 23, 23))
                    .addGroup(panelRingkasanLayout.createSequentialGroup()
                        .addGroup(panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotal)
                            .addComponent(lblNominalTotal))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        panelRingkasanLayout.setVerticalGroup(
            panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelRingkasanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJudulRingkasan)
                .addGap(18, 18, 18)
                .addGroup(panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPaket)
                    .addComponent(lblNamaPaket))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHarga)
                    .addComponent(lblNominalHarga))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelRingkasanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPromo)
                    .addComponent(lblStatusPromo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator9, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNominalTotal)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnSimpanTransaksi.setBackground(new java.awt.Color(0, 0, 0));
        btnSimpanTransaksi.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpanTransaksi.setText("Simpan Transaksi");
        btnSimpanTransaksi.addActionListener(this::btnSimpanTransaksiActionPerformed);

        btnBatal.setForeground(new java.awt.Color(102, 102, 102));
        btnBatal.setText("Batal");

        panelAturanPromo.setBackground(new java.awt.Color(102, 102, 102));
        panelAturanPromo.setForeground(new java.awt.Color(255, 255, 255));

        lblAturanPromo.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        lblAturanPromo.setText("ATURAN PROMO");

        lblKeteranganPromo.setBackground(new java.awt.Color(255, 255, 255));
        lblKeteranganPromo.setText("10x cuci, 1x gratis, kecuali hari minggu dan tanggal merah");

        javax.swing.GroupLayout panelAturanPromoLayout = new javax.swing.GroupLayout(panelAturanPromo);
        panelAturanPromo.setLayout(panelAturanPromoLayout);
        panelAturanPromoLayout.setHorizontalGroup(
            panelAturanPromoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAturanPromoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelAturanPromoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAturanPromo)
                    .addComponent(lblKeteranganPromo))
                .addContainerGap(64, Short.MAX_VALUE))
        );
        panelAturanPromoLayout.setVerticalGroup(
            panelAturanPromoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAturanPromoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblAturanPromo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblKeteranganPromo)
                .addContainerGap(56, Short.MAX_VALUE))
        );

        lblPetugas.setForeground(new java.awt.Color(153, 153, 153));
        lblPetugas.setText("Petugas: Petugas01");

        btnTransaksi.setBackground(new java.awt.Color(255, 255, 255));
        btnTransaksi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnTransaksi.setForeground(new java.awt.Color(0, 0, 0));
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

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(153, 153, 153));
        jButton1.setText("Layanan");
        jButton1.setBorder(null);

        javax.swing.GroupLayout panelSistemCarWashLayout = new javax.swing.GroupLayout(panelSistemCarWash);
        panelSistemCarWash.setLayout(panelSistemCarWashLayout);
        panelSistemCarWashLayout.setHorizontalGroup(
            panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelSistemCarWash)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnKeluar)
                .addGap(14, 14, 14))
            .addComponent(jSeparator1)
            .addComponent(jSeparator8, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                .addGroup(panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTransaksi))
                        .addGap(45, 45, 45)
                        .addComponent(btnCustomer)
                        .addGap(50, 50, 50)
                        .addComponent(btnRiwayat)
                        .addGap(47, 47, 47)
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                                .addComponent(btnSimpanTransaksi)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnBatal)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                                .addGroup(panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblPaketLayanan)
                                    .addComponent(lblTanggal)
                                    .addComponent(lblCustomer)
                                    .addComponent(txtTanggal)
                                    .addComponent(cmbPaketLayanan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cmbCustomer, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(panelJumlahCuci, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(panelRingkasan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(panelAturanPromo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                                        .addComponent(lblPetugas)
                                        .addGap(0, 0, Short.MAX_VALUE)))))))
                .addContainerGap())
        );
        panelSistemCarWashLayout.setVerticalGroup(
            panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                .addGroup(panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(btnKeluar))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelSistemCarWashLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(labelSistemCarWash)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTransaksi)
                    .addComponent(btnCustomer)
                    .addComponent(btnRiwayat)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator8, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                        .addComponent(lblCustomer)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbCustomer, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(lblPaketLayanan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbPaketLayanan, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(lblTanggal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelJumlahCuci, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelSistemCarWashLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpanTransaksi)
                            .addComponent(btnBatal))
                        .addContainerGap(25, Short.MAX_VALUE))
                    .addGroup(panelSistemCarWashLayout.createSequentialGroup()
                        .addComponent(panelRingkasan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(panelAturanPromo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblPetugas)
                        .addGap(76, 76, 76))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelSistemCarWash, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelSistemCarWash, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
  
    private void btnSimpanTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanTransaksiActionPerformed
    String customer = cmbCustomer.getSelectedItem().toString();
    String layanan = cmbPaketLayanan.getSelectedItem().toString();
    String tanggal = txtTanggal.getText();

    int index = cmbPaketLayanan.getSelectedIndex();

    double total =
        Data_store.layanans.get(index).getHarga();

    Transaksi t = new Transaksi(
        customer,
        layanan,
        tanggal,
        total
    );

    Data_store.transaksis.add(t);
    
    int customerIndex =
        cmbCustomer.getSelectedIndex();

    Customer c =
        Data_store.customers.get(customerIndex);

    int jumlahCuci =
        Integer.parseInt(c.getCuci());

    jumlahCuci++;
    if (jumlahCuci % 10 == 0) {

    JOptionPane.showMessageDialog(
        this,
        "Selamat! Customer mendapatkan GRATIS 1x CUCI"
    );
}

    c.setCuci(
        String.valueOf(jumlahCuci)
    );

    JOptionPane.showMessageDialog(
    this,
    "Transaksi berhasil disimpan!"
);

    JOptionPane.showMessageDialog(
        this,
        "Transaksi berhasil disimpan!"
    );

    }//GEN-LAST:event_btnSimpanTransaksiActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {

    cmbCustomer.setSelectedIndex(0);
    cmbPaketLayanan.setSelectedIndex(0);

    tampilRingkasan();
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBatal;
    private javax.swing.JButton btnCustomer;
    private javax.swing.JButton btnRiwayat;
    private javax.swing.JButton btnSimpanTransaksi;
    private javax.swing.JButton btnTransaksi;
    private javax.swing.JComboBox<String> cmbCustomer;
    private javax.swing.JComboBox<String> cmbPaketLayanan;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JSeparator jSeparator7;
    private javax.swing.JSeparator jSeparator8;
    private javax.swing.JSeparator jSeparator9;
    private javax.swing.JLabel labelSistemCarWash;
    private javax.swing.JLabel lblAturanPromo;
    private javax.swing.JLabel lblCustomer;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblInfoPromo;
    private javax.swing.JLabel lblJudulRingkasan;
    private javax.swing.JLabel lblJumlahCuci;
    private javax.swing.JLabel lblKeteranganPromo;
    private javax.swing.JLabel lblNamaPaket;
    private javax.swing.JLabel lblNominalCuci;
    private javax.swing.JLabel lblNominalHarga;
    private javax.swing.JLabel lblNominalTotal;
    private javax.swing.JLabel lblPaket;
    private javax.swing.JLabel lblPaketLayanan;
    private javax.swing.JLabel lblPetugas;
    private javax.swing.JLabel lblProgesCuci;
    private javax.swing.JLabel lblPromo;
    private javax.swing.JLabel lblStatusPromo;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalCuci;
    private javax.swing.JPanel panelAturanPromo;
    private javax.swing.JPanel panelJumlahCuci;
    private javax.swing.JPanel panelRingkasan;
    private javax.swing.JPanel panelSistemCarWash;
    private javax.swing.JTextField txtTanggal;
    // End of variables declaration//GEN-END:variables
}
