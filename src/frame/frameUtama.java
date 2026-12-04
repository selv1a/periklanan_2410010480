/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package frame;

import frame.frameDetailOrder;
import frame.frameIklan;

/**
 *
 * @author acer
 */
public class frameUtama extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frameUtama.class.getName());

    public frameUtama() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnIklan = new javax.swing.JButton();
        btnWaktuTayang = new javax.swing.JButton();
        btnJamTayang = new javax.swing.JButton();
        btnUser = new javax.swing.JButton();
        btnOrders = new javax.swing.JButton();
        btnDetailOrder = new javax.swing.JButton();
        btnKontrak = new javax.swing.JButton();
        btnKonfirmasi = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 0, 204));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("MENU UTAMA PERIKLANAN");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(63, 63, 63))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel2)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        btnIklan.setText("Data Iklan");
        btnIklan.addActionListener(this::btnIklanActionPerformed);

        btnWaktuTayang.setText("Data Waktu Tayang");
        btnWaktuTayang.addActionListener(this::btnWaktuTayangActionPerformed);

        btnJamTayang.setText("Data Jam Tayang");
        btnJamTayang.addActionListener(this::btnJamTayangActionPerformed);

        btnUser.setText("Data User");
        btnUser.addActionListener(this::btnUserActionPerformed);

        btnOrders.setText("Data Orders");
        btnOrders.addActionListener(this::btnOrdersActionPerformed);

        btnDetailOrder.setText("Data Detail Order");
        btnDetailOrder.addActionListener(this::btnDetailOrderActionPerformed);

        btnKontrak.setText("Data Kontrak");
        btnKontrak.addActionListener(this::btnKontrakActionPerformed);

        btnKonfirmasi.setText("Data Konfirmasi");
        btnKonfirmasi.addActionListener(this::btnKonfirmasiActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnUser)
                    .addComponent(btnJamTayang)
                    .addComponent(btnWaktuTayang)
                    .addComponent(btnIklan))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnKonfirmasi)
                    .addComponent(btnKontrak)
                    .addComponent(btnDetailOrder)
                    .addComponent(btnOrders))
                .addContainerGap(29, Short.MAX_VALUE))
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btnDetailOrder, btnIklan, btnJamTayang, btnKonfirmasi, btnKontrak, btnOrders, btnUser, btnWaktuTayang});

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnIklan)
                    .addComponent(btnOrders))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnWaktuTayang)
                    .addComponent(btnDetailOrder))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnJamTayang)
                    .addComponent(btnKontrak))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUser)
                    .addComponent(btnKonfirmasi))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnIklanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIklanActionPerformed
        new frameIklan().setVisible(true);
    }//GEN-LAST:event_btnIklanActionPerformed

    private void btnWaktuTayangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnWaktuTayangActionPerformed
        new frameWaktuTayang().setVisible(true);
    }//GEN-LAST:event_btnWaktuTayangActionPerformed

    private void btnJamTayangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJamTayangActionPerformed
        new frameJamTayang().setVisible(true);
    }//GEN-LAST:event_btnJamTayangActionPerformed

    private void btnUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUserActionPerformed
        new frameUser().setVisible(true);
    }//GEN-LAST:event_btnUserActionPerformed

    private void btnOrdersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdersActionPerformed
        new frameOrders().setVisible(true);
    }//GEN-LAST:event_btnOrdersActionPerformed

    private void btnDetailOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetailOrderActionPerformed
        new frameDetailOrder().setVisible(true);
    }//GEN-LAST:event_btnDetailOrderActionPerformed

    private void btnKontrakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKontrakActionPerformed
        new frameKontrak().setVisible(true);
    }//GEN-LAST:event_btnKontrakActionPerformed

    private void btnKonfirmasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKonfirmasiActionPerformed
        new frameKonfirmasi().setVisible(true);
    }//GEN-LAST:event_btnKonfirmasiActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new frameUtama().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDetailOrder;
    private javax.swing.JButton btnIklan;
    private javax.swing.JButton btnJamTayang;
    private javax.swing.JButton btnKonfirmasi;
    private javax.swing.JButton btnKontrak;
    private javax.swing.JButton btnOrders;
    private javax.swing.JButton btnUser;
    private javax.swing.JButton btnWaktuTayang;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
