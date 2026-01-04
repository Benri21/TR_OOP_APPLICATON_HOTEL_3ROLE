package View;

import Controller.ResepsionisController; 
import javax.swing.JOptionPane;      
import javax.swing.JPanel; 
import javax.swing.table.DefaultTableModel; 
import java.awt.event.ActionEvent;
public class CheckinRcp extends javax.swing.JPanel {
    
    private String selectedBookingId = null;

    /**
     * Creates new form CheckinRcp
     */
    private ResepsionisController controll = new ResepsionisController();
    
    public CheckinRcp() {
        initComponents();
        setSize(928,674);
        loadTableCheckIO();
    }
    
    public void loadTableCheckIO() {
        try {
            // Setup Model Tabel (Columns: Booking ID, Room, Full Name, NIK, Checkin Date, Status)
           jTable5.setModel(controll.createTableCheckIn());
            controll.tampilkanDataCheckIn();
            jTable5.setModel(controll.getTableModel());

            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data Check-in/out: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        judul = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable5 = new javax.swing.JTable();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        judul.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 24)); // NOI18N
        judul.setText("CHECK IN");

        jButton2.setBackground(new java.awt.Color(0, 102, 51));
        jButton2.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("CONFIRM CHECKIN");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(255, 0, 0));
        jButton3.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("DELETE BOOKING");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jTable5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jTable5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Booking Id", "Room", "NIK", "Check In", "Check Out", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable5MouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(jTable5);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 869, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(judul)
                            .addGap(752, 752, 752))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 172, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(69, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(judul)
                .addGap(21, 21, 21)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(166, 166, 166))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 966, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 686, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 6, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
         int selectedRow = jTable5.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris booking untuk Check-in.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // Ambil data dari kolom tabel (Asumsi: 0: Booking ID, 1: No. Kamar, 5: Status)
            int bookingId = Integer.parseInt(jTable5.getValueAt(selectedRow, 0).toString()); 
            String noRoom = jTable5.getValueAt(selectedRow, 1).toString(); 
            String statusSaatIni = jTable5.getValueAt(selectedRow, 5).toString();

            // Cek status booking yang diizinkan Check-in
            if (statusSaatIni.equalsIgnoreCase("CheckedIn") || statusSaatIni.equalsIgnoreCase("CheckedOut") || statusSaatIni.equalsIgnoreCase("Canceled")) {
                JOptionPane.showMessageDialog(this, "Booking sudah Check-in atau sudah diproses.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Panggil Controller untuk Check-in
            if (controll.checkIn(bookingId, noRoom)) {
                // Notifikasi sukses sudah ada di Controller, cukup refresh tabel
                loadTableCheckIO(); 
            } 
            
        } catch (NumberFormatException e) {
             JOptionPane.showMessageDialog(this, "Kesalahan Format Data. Pastikan data ID Booking benar.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
             JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat memproses Check-in: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
         int selectedRow = jTable5.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris booking yang akan diproses.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            // ... di dalam jButton3ActionPerformed
            int bookingId = Integer.parseInt(jTable5.getValueAt(selectedRow, 0).toString()); 
            String noRoom = jTable5.getValueAt(selectedRow, 1).toString(); 
            String statusSaatIni = jTable5.getValueAt(selectedRow, 5).toString(); // <--- FIXED: Index 6 untuk Status
// ... 

            // LOGIKA CHECK OUT (Jika status CheckedIn)
            if (statusSaatIni.equalsIgnoreCase("CheckedIn")) {
                int confirm = JOptionPane.showConfirmDialog(this, "Konfirmasi Check Out Booking ID " + bookingId + "?", "Check Out", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (controll.checkOut(bookingId, noRoom)) {
                        loadTableCheckIO(); // Refresh tabel
                    }
                }
            // LOGIKA BATALKAN BOOKING (Jika status Approved atau Pending)
            } else if (statusSaatIni.equalsIgnoreCase("Approved") || statusSaatIni.equalsIgnoreCase("Pending")) {
                int confirm = JOptionPane.showConfirmDialog(this, "Yakin Batalkan Booking ID " + bookingId + "? Tindakan ini tidak bisa dibatalkan.", "Batalkan Booking", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                     if (controll.batalkanBooking(bookingId)) {
                        loadTableCheckIO(); // Refresh tabel
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Aksi tidak valid untuk status " + statusSaatIni + ".", "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
             JOptionPane.showMessageDialog(this, "Kesalahan Format Data. Pastikan data ID Booking benar.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat memproses: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTable5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable5MouseClicked
        int row = jTable5.getSelectedRow();
        if (row >= 0) {

            this.selectedBookingId = jTable5.getValueAt(row, 0).toString();
            System.out.println("ID Terpilih: " + this.selectedBookingId);
        }
    }//GEN-LAST:event_jTable5MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable5;
    private javax.swing.JLabel judul;
    // End of variables declaration//GEN-END:variables
}
