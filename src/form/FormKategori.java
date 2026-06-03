package form;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormKategori extends javax.swing.JDialog {

       
    private PreparedStatement ps;
    private ResultSet rs;
    private final Connection konDB;
    DefaultTableModel tableModel;

    public FormKategori() {
        initComponents();
        konDB = KelasKoneksi.koneksiDB();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblfk = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblik = new javax.swing.JLabel();
        lblnk = new javax.swing.JLabel();
        txtid = new javax.swing.JTextField();
        txtnk = new javax.swing.JTextField();
        lblsearch = new javax.swing.JLabel();
        txtsearch = new javax.swing.JTextField();
        btnadd = new javax.swing.JButton();
        btnupdate = new javax.swing.JButton();
        btncancel = new javax.swing.JButton();
        btndelete = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblkategori = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 153, 153));

        lblfk.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblfk.setForeground(new java.awt.Color(255, 51, 51));
        lblfk.setText("FORM KATEGORI");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblfk)
                .addGap(261, 261, 261))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(lblfk)
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(255, 204, 204));

        lblik.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblik.setForeground(new java.awt.Color(255, 255, 255));
        lblik.setText("ID KATEGORI");

        lblnk.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblnk.setForeground(new java.awt.Color(255, 255, 255));
        lblnk.setText("NAMA KATEGORI");

        lblsearch.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        lblsearch.setForeground(new java.awt.Color(204, 255, 204));
        lblsearch.setText("Search");

        txtsearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtsearchKeyReleased(evt);
            }
        });

        btnadd.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btnadd.setText("ADD");
        btnadd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnaddActionPerformed(evt);
            }
        });

        btnupdate.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btnupdate.setText("UPDATE");
        btnupdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnupdateActionPerformed(evt);
            }
        });

        btncancel.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btncancel.setForeground(new java.awt.Color(204, 0, 0));
        btncancel.setText("CANCEL");
        btncancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncancelActionPerformed(evt);
            }
        });

        btndelete.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btndelete.setForeground(new java.awt.Color(204, 0, 0));
        btndelete.setText("DELETE");
        btndelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btndeleteActionPerformed(evt);
            }
        });

        tblkategori.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "ID", "NAMA"
            }
        ));
        tblkategori.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblkategoriMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblkategori);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 546, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btnadd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnupdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btncancel, javax.swing.GroupLayout.DEFAULT_SIZE, 107, Short.MAX_VALUE)
                            .addComponent(btndelete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(19, 19, 19))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblik)
                            .addComponent(lblnk))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtnk, javax.swing.GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE)
                            .addComponent(txtid))
                        .addGap(18, 18, 18)
                        .addComponent(lblsearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblik)
                            .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtnk, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblnk))
                            .addComponent(lblsearch))))
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnadd)
                        .addGap(18, 18, 18)
                        .addComponent(btnupdate)
                        .addGap(18, 18, 18)
                        .addComponent(btncancel)
                        .addGap(18, 18, 18)
                        .addComponent(btndelete))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(78, Short.MAX_VALUE))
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
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    //1
    public DefaultTableModel getModelKategori(){
        
        Object[][] data = null;
        
        try{
            String query = "SELECT * FROM kategori";
            
            ps = konDB.prepareStatement(query);
            rs = ps.executeQuery();
            rs.last();
            int i = rs.getRow();
            rs.beforeFirst();
            
            data = new Object[i][2];
            i = 0;
            
            while(rs.next()) {
                data[i][0] = rs.getString("id");
                data[i][1] = rs.getString("nama");
                i++;
            }
            
        } catch(SQLException e){
            System.out.println("Model Kategori Error "+e.getMessage());
        }
        
        String[] judulTable = {"ID", "NAMA KATEGORI"};
        tableModel = new DefaultTableModel(data, judulTable);
        return tableModel;
    }
    
    //3
    public void clearData() {
        txtid.setText("");
        txtnk.setText("");
        txtsearch.setText("");
        
    }
    
    //4
    public void tampilData() {
        try{
            String query = "SELECT * FROM kategori WHERE id=?";
            ps = konDB.prepareStatement(query);
            ps.setString(1, txtid.getText());
            rs = ps.executeQuery();
            
            if(rs.next()) {
            txtnk.setText(rs.getString("nama"));
        }else {
                clearData();
            }
            
        }catch(SQLException e) {
            System.out.println("Tampil data error "+e.getMessage());
        }
    }
    
    //7
    public void addData(){
        try{
            String query = "INSERT INTO kategori VALUES(?,?)";
            ps = konDB.prepareStatement(query);
            ps.setString(1, null);
            ps.setString(2, txtnk.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "add data sukses");
            
        }catch(SQLException e){
            System.out.println("add error "+e.getMessage());
            JOptionPane.showMessageDialog(null, "add data gagal");
        }
    }
    
    //9
    public void updateData(){
        try{
            String query = "UPDATE kategori SET nama=? WHERE id=?";
            ps = konDB.prepareStatement(query);
            ps.setString(1, txtnk.getText());
            ps.setString(2, txtid.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "update data sukses");
            
        }catch(SQLException e){
            System.out.println("update error "+e.getMessage());
            JOptionPane.showMessageDialog(null, "update data gagal");
        }
    }
    
    //11
    public void deleteData(){
        try{
            String query = "DELETE FROM kategori WHERE id=?";
            ps = konDB.prepareStatement(query);
            ps.setString(1, txtid.getText());
            ps.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "delete data sukses");
            
        }catch(SQLException e){
            System.out.println("update error "+e.getMessage());
            JOptionPane.showMessageDialog(null, "delete data gagal");
        }
    }
    
    //13
    public DefaultTableModel getModelSearch(String cari){
        
        Object[][]data = null;
        
        try{
            String query = "SELECT * FROM kategori WHERE id LIKE? OR nama LIKE?";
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
                data[i][0] = rs.getString("id");
                data[i][1] = rs.getString("nama");
                i++;
            }
        }catch(SQLException e){
            System.out.println("model search error "+e.getMessage());
        }
        String[] judulTable = {"ID", "NAMA"};
        tableModel = new DefaultTableModel(data, judulTable);
        return tableModel;
    }
    
    //10 
    private void btnupdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnupdateActionPerformed
        updateData();
        tblkategori.setModel(getModelKategori());
        clearData();
    }//GEN-LAST:event_btnupdateActionPerformed
    
    //2
    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        tblkategori.setModel(getModelKategori());
        txtid.setEditable(false);
    }//GEN-LAST:event_formWindowOpened

    //5
    private void tblkategoriMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblkategoriMouseClicked
        txtid.setText(tableModel.getValueAt(tblkategori.getSelectedRow(), 0).toString());
        tampilData();
    }//GEN-LAST:event_tblkategoriMouseClicked

    //6
    private void btncancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncancelActionPerformed
        clearData();
        tblkategori.setModel(getModelKategori());
    }//GEN-LAST:event_btncancelActionPerformed

    //8
    private void btnaddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnaddActionPerformed
        addData();
        tblkategori.setModel(getModelKategori());
        clearData();
        
    }//GEN-LAST:event_btnaddActionPerformed

    //12
    private void btndeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndeleteActionPerformed
        int jawab = JOptionPane.showConfirmDialog(null, "Yakin Delete?", "Confirm", JOptionPane.YES_NO_CANCEL_OPTION);
        if(jawab == JOptionPane.YES_OPTION) {
            deleteData();
        }
        tblkategori.setModel (getModelKategori());
    }//GEN-LAST:event_btndeleteActionPerformed
    
    //14
    private void txtsearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtsearchKeyReleased
        if(txtsearch.getText().trim().equals("")){
            tblkategori.setModel(getModelKategori());
        }else{
            tblkategori.setModel(getModelSearch(txtsearch.getText()));
        }
    }//GEN-LAST:event_txtsearchKeyReleased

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
            java.util.logging.Logger.getLogger(FormKategori.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormKategori.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormKategori.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormKategori.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FormKategori dialog = new FormKategori();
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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblfk;
    private javax.swing.JLabel lblik;
    private javax.swing.JLabel lblnk;
    private javax.swing.JLabel lblsearch;
    private javax.swing.JTable tblkategori;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txtnk;
    private javax.swing.JTextField txtsearch;
    // End of variables declaration//GEN-END:variables

}
