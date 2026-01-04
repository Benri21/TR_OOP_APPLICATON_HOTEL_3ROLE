package View;

import Controller.ResepsionisController;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
/**
 *
 * @author samuelrrrrr
 */
public class CheckoutRcp extends javax.swing.JPanel {

    ResepsionisController rc;
    private int selectedBookingId = -1;
    private String selectedNoRoom = null;
    /**
     * Creates new form CheckoutRcp
     */
    public CheckoutRcp() {
        initComponents();
        rc = new ResepsionisController();
        
        tampilkanDataCheckout();
        jTable5.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                // Pastikan event tidak dipicu dua kali dan ada baris yang terpilih
                if (!e.getValueIsAdjusting() && jTable5.getSelectedRow() != -1) {
                    int row = jTable5.getSelectedRow();
                    
                    try {
                        // Kolom 0 adalah Booking Id (Integer)
                        
                        String status = jTable5.getValueAt(row, 5).toString();
                        
                        Object idValue = jTable5.getValueAt(row, 0);
                        selectedBookingId = Integer.parseInt(idValue.toString());
                        
                        // Kolom 1 adalah Room Number (String)
                        selectedNoRoom = jTable5.getValueAt(row, 1).toString();
                        
                        if (!"CheckedIn".equalsIgnoreCase(status)) {
                        selectedBookingId = -1;
                        selectedNoRoom = null;
                        // jTable5.clearSelection(); // Opsional: Hapus seleksi otomatis
                        JOptionPane.showMessageDialog(null, "Hanya booking status 'CheckedIn' yang bisa di-Check Out.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    }
                        
                    } catch (NumberFormatException ex) {
                        selectedBookingId = -1;
                        selectedNoRoom = null;
                        System.err.println("Error parsing data: " + ex.getMessage());
                    }
                } else {
                    selectedBookingId = -1;
                    selectedNoRoom = null;
                }
            }
        });
    }
    
    public void tampilkanDataCheckout(){
        // Set Model table menggunakan metode dari controller
        jTable5.setModel(rc.createTableCheckOut());
        // Isi data ke dalam model table
        rc.tampilkanDataCheckOut(); 
        
        // Opsional: Atur lebar kolom agar terlihat rapi
        if(jTable5.getColumnCount() > 0) {
            jTable5.getColumnModel().getColumn(0).setPreferredWidth(50); // Booking Id
            jTable5.getColumnModel().getColumn(1).setPreferredWidth(40); // Room
            jTable5.getColumnModel().getColumn(2).setPreferredWidth(100); // NIK
            jTable5.getColumnModel().getColumn(3).setPreferredWidth(80); // Checkin Date
            jTable5.getColumnModel().getColumn(4).setPreferredWidth(80); // Checkin Date
            jTable5.getColumnModel().getColumn(5).setPreferredWidth(100); // 5: Status
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        judul = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable5 = new javax.swing.JTable();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        judul.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 24)); // NOI18N
        judul.setText("CHECK OUT");

        jButton2.setBackground(new java.awt.Color(0, 102, 51));
        jButton2.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("CONFIRM CHECKOUT");
        jButton2.setToolTipText("");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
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
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton2)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 869, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(judul)))
                .addGap(63, 63, 63))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(judul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 966, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 686, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 219, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        // TODO add your handling code here:
        // Cek apakah ada baris yang dipilih
        if (selectedBookingId == -1) {
            JOptionPane.showMessageDialog(this, "Mohon pilih data booking yang akan di-Check Out.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Konfirmasi sebelum melakukan aksi
        int confirm = JOptionPane.showConfirmDialog(this, 
                "Anda yakin ingin melakukan CHECK OUT untuk Booking ID: " + selectedBookingId + " (Room: " + selectedNoRoom + ")?", 
                "Konfirmasi Check Out", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            // Panggil method checkOut dari Controller
            boolean success = rc.checkOut(selectedBookingId, selectedNoRoom);

            if (success) {
                // Jika sukses, refresh tabel untuk menghilangkan data yang baru saja di-Check Out
                tampilkanDataCheckout();
                // Reset selected values
                selectedBookingId = -1;
                selectedNoRoom = null;
            } else {
                // Pesan error sudah ditangani di Controller, tapi ini sebagai fallback
                JOptionPane.showMessageDialog(this, "Check Out gagal! Silakan cek log error.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTable5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable5MouseClicked
        int row = jTable5.getSelectedRow();
        if (row >= 0) {
            try {
            // Mengambil Booking ID (kolom 0) dan mengonversinya ke int
            this.selectedBookingId = Integer.parseInt(jTable5.getValueAt(row, 0).toString());
            
            // Mengambil No Room (kolom 1)
            this.selectedNoRoom = jTable5.getValueAt(row, 1).toString();
            
            // Opsional: Cek Status untuk tujuan debug, Status ada di index 5
            // String status = jTable5.getValueAt(row, 5).toString();
            // System.out.println("ID Terpilih: " + this.selectedBookingId + ", Room: " + this.selectedNoRoom + ", Status: " + status);
            
        } catch (Exception e) {
            System.err.println("Error di MouseClicked: " + e.getMessage());
            this.selectedBookingId = -1;
            this.selectedNoRoom = null;
        }
        }
    }//GEN-LAST:event_jTable5MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable5;
    private javax.swing.JLabel judul;
    // End of variables declaration//GEN-END:variables
}
