package form;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormItem extends javax.swing.JDialog {
    
    private PreparedStatement ps;
    private ResultSet rs;
    private final Connection konDB;
    DefaultTableModel tableModel;

    
    public FormItem() {
        initComponents();
        konDB = KelasKoneksi.koneksiDB();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lbljudul = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lbliditem = new javax.swing.JLabel();
        lblkategori = new javax.swing.JLabel();
        lblnamaitem = new javax.swing.JLabel();
        lblharga = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        comboKategori = new javax.swing.JComboBox();
        txtNama = new javax.swing.JTextField();
        txtHarga = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblItem = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnadd = new javax.swing.JButton();
        btnupdate = new javax.swing.JButton();
        btncancel = new javax.swing.JButton();
        btndelete = new javax.swing.JButton();
        txtSearch = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 153, 153));

        lbljudul.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        lbljudul.setForeground(new java.awt.Color(255, 51, 51));
        lbljudul.setText("FORM ITEM");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbljudul)
                .addGap(344, 344, 344))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbljudul)
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));

        lbliditem.setFont(new java.awt.Font("Sylfaen", 1, 16)); // NOI18N
        lbliditem.setForeground(new java.awt.Color(255, 255, 255));
        lbliditem.setText("ID ITEM");

        lblkategori.setFont(new java.awt.Font("Sylfaen", 1, 16)); // NOI18N
        lblkategori.setForeground(new java.awt.Color(255, 255, 255));
        lblkategori.setText("KATEGORI");

        lblnamaitem.setFont(new java.awt.Font("Sylfaen", 1, 16)); // NOI18N
        lblnamaitem.setForeground(new java.awt.Color(255, 255, 255));
        lblnamaitem.setText("NAMA ITEM");

        lblharga.setFont(new java.awt.Font("Sylfaen", 1, 16)); // NOI18N
        lblharga.setForeground(new java.awt.Color(255, 255, 255));
        lblharga.setText("HARGA");

        comboKategori.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        tblItem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "NAMA KATEGORI", "ID ITEM", "NAMA ITEM", "HARGA"
            }
        ));
        tblItem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblItemMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblItem);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 0));
        jLabel1.setText("Search by Item");

        btnadd.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        btnadd.setText("ADD");
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });

        btnupdate.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        btnupdate.setText("UPDATE");
        btnupdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnupdateActionPerformed(evt);
            }
        });

        btncancel.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        btncancel.setForeground(new java.awt.Color(204, 0, 0));
        btncancel.setText("CANCEL");
        btncancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncancelActionPerformed(evt);
            }
        });

        btndelete.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        btndelete.setForeground(new java.awt.Color(204, 0, 0));
        btndelete.setText("DELETE");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });

        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(lblnamaitem)
                                .addGap(23, 23, 23)
                                .addComponent(txtNama))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(lblharga)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(lbliditem)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(lblkategori)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(comboKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(59, 59, 59)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(174, 174, 174))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 617, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnadd, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnupdate, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btncancel, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btndelete, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(39, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblkategori)
                    .addComponent(comboKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbliditem)
                    .addComponent(txtID, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblnamaitem)
                    .addComponent(txtNama, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblharga)
                    .addComponent(txtHarga, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                    .addComponent(jLabel1)
                    .addComponent(txtSearch, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnadd, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnupdate, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btncancel, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btndelete, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public DefaultTableModel getModelItem(){
        
        Object[][] data = null;
        
        try{
            String query = "SELECT kategori.nama AS nama_kategori, item.id, item.nama, item.harga "
                    + "FROM kategori INNER JOIN item "
                    + "ON kategori.id = item.kategori_id "
                    + "ORDER BY item.id";
            
            ps = konDB.prepareStatement(query);
            rs = ps.executeQuery();
            rs.last();
            int i = rs.getRow();
            rs.beforeFirst();
            
            data = new Object[i][4];
            i = 0;
            
            while(rs.next()) {
                data[i][0] = rs.getString("nama_kategori");
                data[i][1] = rs.getString("id");
                data[i][2] = rs.getString("nama");
                data[i][3] = rs.getString("harga");
                i++;
            }
            
        } catch(SQLException e){
            System.out.println("Model Kategori Error "+e.getMessage());
        }
        
        String[] judulTable = {"NAMA KATEGORI", "ID ITEM", "NAMA ITEM", "HARGA"};
        tableModel = new DefaultTableModel(data, judulTable);
        return tableModel;
    }
    
    public void comboKategori() {
        
        try{
            String query = "SELECT id, nama FROM kategori";
            ps = konDB.prepareStatement(query);
            rs = ps.executeQuery(); //kalo pake select
            
            comboKategori.removeAllItems();
            comboKategori.addItem("Pilih");
            
            while(rs.next()){
                comboKategori.addItem(rs.getString("id") +"-" +rs.getString("nama"));
            }
            
            
        }catch(SQLException e){
            System.out.println("combo error " +e.getMessage());
        }
    }
    
    public void clearData() {
        comboKategori.setSelectedIndex(0);
        txtID.setText("");
        txtNama.setText("");
        txtHarga.setText("");
        txtSearch.setText("");
        
    }
    
   // Tampil Data
    public void tampilData() {
        try{
            String query = "SELECT kategori.nama AS nama_kategori, "
                    + "item.kategori_id, item.nama, item.harga "
                    + "FROM kategori INNER JOIN item "
                    + "ON kategori.id = item.kategori_id "
                    + "WHERE item.id=?";
            ps = konDB.prepareStatement(query);
            ps.setString(1, txtID.getText());
            rs = ps.executeQuery();
            
            if(rs.next()) {
            comboKategori.setSelectedItem(rs.getString("kategori_id") +"-" +rs.getString("nama_kategori"));
            txtNama.setText(rs.getString("nama"));
            txtHarga.setText(rs.getString("harga"));
        }else {
                clearData();
            }
            
        }catch(SQLException e) {
            System.out.println("Tampil data error "+e.getMessage());
        }
    }
    
    // Add Item
    public void addData(){
        try{
            String addItem = "INSERT INTO item VALUES(?, ?, ?, ?)";
            ps = konDB.prepareStatement(addItem);
            ps.setString(1, comboKategori.getSelectedItem().toString().substring(0, 1));
            ps.setString(2, null);
            ps.setString(3, txtNama.getText());
            ps.setString(4, txtHarga.getText());
            ps.executeUpdate();
            
            // Ambil id terakhir
            String lastId = "SELECT id FROM item ORDER BY id DESC LIMIT 1";
            ps = konDB.prepareStatement(lastId); 
            rs = ps.executeQuery(); // select = menampilkan
            rs.first();
            String ambilId = rs.getString("id");
            System.out.println(ambilId);
            
            // Add To Stok
            String addStok = "INSERT INTO stok VALUES(?, ?, ?, now())";
            ps = konDB.prepareStatement(addStok);
            ps.setString(1, null);
            ps.setString(2, ambilId);
            ps.setString(3, "0");
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "add data sukses");
            
        }catch(SQLException e){
            System.out.println("add error "+e.getMessage());
            JOptionPane.showMessageDialog(null, "add data gagal");
        }
    }
    
    // Update Data
    public void updateData(){
        try{
            String query = "UPDATE item SET kategori_id=?, nama=?, harga=? WHERE id=?";
            
            ps = konDB.prepareStatement(query);
            ps.setString(1, comboKategori.getSelectedItem().toString().split("-")[0]);
            ps.setString(2, txtNama.getText());
            ps.setString(3, txtHarga.getText());
            ps.setString(4, txtID.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "update data sukses");
            
        }catch(SQLException e){
            System.out.println("update error "+e.getMessage());
            JOptionPane.showMessageDialog(null, "update data gagal");
        }
    }
    
    // Delete Data
    public void deleteData(){
        try{
            //Hapus Stok
            String delStok = "DELETE FROM stok WHERE item_id=?";
            ps = konDB.prepareStatement(delStok);
            ps.setString(1, txtID.getText());
            ps.executeUpdate();
            
            // Hapus Item
            String delItem = "DELETE FROM item WHERE id=?";
            ps = konDB.prepareStatement(delItem);
            ps.setString(1, txtID.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "delete data sukses");
            
        }catch(SQLException e){
            System.out.println("delete error "+e.getMessage());
            JOptionPane.showMessageDialog(null, "delete data gagal");
        }
    }
    
    //Search
    public DefaultTableModel getModelSearch(String cari){
        
        Object[][]data = null;
        
        try{
            String query = "SELECT k.nama AS nama_kategori, i.nama "
                    + "FROM kategori k INNER JOIN item i "
                    + "ON k.id = i.kategori_id "
                    + "WHERE k.nama LIKE ? OR i.nama LIKE ?";
            ps = konDB.prepareStatement(query);
            ps.setString(1, "%" +cari +"%");
            ps.setString(2, "%" +cari +"%");
            rs = ps.executeQuery();
            rs.last();
            int i = rs.getRow();
            rs.beforeFirst();
            
            data = new Object[i][2];
            i = 0;
            while(rs.next()){
                data[i][0] = rs.getString("nama_kategori");
                data[i][1] = rs.getString("nama");
                i++;
            }
        }catch(SQLException e){
            System.out.println("model search error "+e.getMessage());
        }
        String[] judulTable = {"KATEGORI", "NAMA BARANG"};
        tableModel = new DefaultTableModel(data, judulTable);
        return tableModel;
    }
    
    
    // Add Data
    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
        if(comboKategori.getSelectedItem().equals("")){
            JOptionPane.showMessageDialog(null, "kategori wajib dipilih");
        }else{
            addData();
        }
        clearData();
        
        tblItem.setModel(getModelItem());
    }//GEN-LAST:event_btnaddActionPerformed

    private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnupdateActionPerformed
        updateData();
        tblItem.setModel(getModelItem());
    }//GEN-LAST:event_btnupdateActionPerformed

    private void btncancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancelActionPerformed
        clearData();
    }//GEN-LAST:event_btncancelActionPerformed

    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
        int jawab = JOptionPane.showConfirmDialog(null, "Yakin Delete?", "Confirm", JOptionPane.YES_NO_CANCEL_OPTION);
        if(jawab == JOptionPane.YES_OPTION) {
            deleteData();
        }
        tblItem.setModel (getModelItem());
    }//GEN-LAST:event_btndeleteActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tblItem.setModel(getModelItem());
        comboKategori();
    }//GEN-LAST:event_formWindowOpened

    private void tblItemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblItemMouseClicked
        txtID.setText(tableModel.getValueAt(tblItem.getSelectedRow(), 1).toString());
        tampilData();
    }//GEN-LAST:event_tblItemMouseClicked

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        if(txtSearch.getText().trim().equals("")){
            tblItem.setModel(getModelItem());
        }else{
            tblItem.setModel(getModelSearch(txtSearch.getText()));
        }
    }//GEN-LAST:event_txtSearchKeyReleased

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormItem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormItem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormItem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormItem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FormItem dialog = new FormItem();
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnadd;
    private javax.swing.JButton btncancel;
    private javax.swing.JButton btndelete;
    private javax.swing.JButton btnupdate;
    private javax.swing.JComboBox comboKategori;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblharga;
    private javax.swing.JLabel lbliditem;
    private javax.swing.JLabel lbljudul;
    private javax.swing.JLabel lblkategori;
    private javax.swing.JLabel lblnamaitem;
    private javax.swing.JTable tblItem;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
