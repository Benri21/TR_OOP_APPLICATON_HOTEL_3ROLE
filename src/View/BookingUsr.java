/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package View;

import Controller.GuestBookingControll; // gunakan controller yang kamu kirim
import java.awt.Image;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author samuelrrrrr
 */
public class BookingUsr extends javax.swing.JPanel {
    private int currentUserId;
    private final GuestBookingControll bookingController;

    /**
     * Creates new form BookingUsr
     */
    public BookingUsr(int userId) {
    initComponents();
     this.currentUserId = userId;
    bookingController = new GuestBookingControll(userId);

    initListeners();
    updateRoomImage((String) Type.getSelectedItem());
 
}
  

private void initListeners() {
    Type.addActionListener(e -> {
        String selected = (String) Type.getSelectedItem();
        updateRoomImage(selected);
        updatePriceLabelFromRoom();
    });

    NoRoom.addFocusListener(new java.awt.event.FocusAdapter() {
        @Override
        public void focusLost(java.awt.event.FocusEvent e) {
            updatePriceLabelFromRoom();
        }
    });

    jButtonUsrBooking.addActionListener(e -> doBooking());
}

    
    private void updateRoomImage(String tipe) {
        try {
            String path = "/View/img/" + tipe.toLowerCase() + ".jpeg";
            ImageIcon original = new ImageIcon(getClass().getResource(path));
            Image scaled = original.getImage().getScaledInstance(jLabel1.getWidth(), jLabel1.getHeight(), Image.SCALE_SMOOTH);
            jLabel1.setIcon(new ImageIcon(scaled));
        } catch (Exception ex) {
        }
    }
    
    private void updatePriceLabelFromRoom() {
        String noRoom = NoRoom.getText().trim();
        if (noRoom.isEmpty()) {
            price.setText("");
            return;
        }

        double basePrice = bookingController.getBasePricePublic(noRoom);
        if (basePrice <= 0) {
            price.setText("Room not found");
        } else {
            price.setText("Rp " + String.format("%.0f", basePrice) + " / malam");
        }
    }
    
        private void doBooking() {
        try {
            // Ambil input user
            String noRoom = NoRoom.getText().trim();
            String fullName = FullName.getText().trim();
            String phone = Phone.getText().trim();
            String cashText = jTextField3.getText().trim();

            // Validasi input wajib
            if (noRoom.isEmpty() || fullName.isEmpty() || phone.isEmpty() || cashText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Ambil tanggal
            Date checkInDate = jDateChooser2.getDate();  // check-in
            Date checkOutDate = jDateChooser1.getDate(); // check-out

            if (checkInDate == null || checkOutDate == null) {
                JOptionPane.showMessageDialog(this, "Please select both check-in and check-out dates!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDate checkIn = checkInDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate checkOut = checkOutDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            // Validasi tanggal
            if (!checkIn.isBefore(checkOut)) {
                JOptionPane.showMessageDialog(this, "Check-out must be after check-in!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (checkIn.isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(this, "Check-in must be today or later!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            long days = ChronoUnit.DAYS.between(checkIn, checkOut);

            // Ambil harga kamar
            double basePrice = bookingController.getBasePricePublic(noRoom);
            if (basePrice <= 0) {
                JOptionPane.showMessageDialog(this, "Room not found or price is 0!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            double totalPrice = basePrice * days;

            // Validasi uang user
            double userCash;
            try {
                userCash = Double.parseDouble(cashText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Cash must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (userCash < totalPrice) {
                JOptionPane.showMessageDialog(this, "Not enough cash! Minimum required: Rp " + String.format("%.0f", totalPrice),
                        "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // --- PERUBAHAN: Memasukkan fullName ke dalam parameter ---
            boolean ok = bookingController.buatBooking(noRoom, fullName, checkIn, checkOut);

            if (ok) {
                JOptionPane.showMessageDialog(this, "Booking saved (Pending). Total: Rp " + String.format("%.0f", totalPrice));
                resetForm();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create booking! Check availability or console logs.", "Error", JOptionPane.ERROR_MESSAGE);
                System.out.println("Booking failed: " + noRoom);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Unexpected error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

private void resetForm() {
    NoRoom.setText("");
    FullName.setText("");
    Phone.setText("");
    jTextField3.setText("");
    jDateChooser2.setDate(null); // reset check-in
    jDateChooser1.setDate(null); // reset check-out
    price.setText("");
}




    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        judul = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        NoRoom = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        Type = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jButtonUsrBooking = new javax.swing.JButton();
        judul1 = new javax.swing.JLabel();
        FullName = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        Phone = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        price = new javax.swing.JLabel();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(204, 204, 204));
        jLabel4.setText("See and manage your cureent reservations");

        judul.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 24)); // NOI18N
        judul.setText("BOOKING");

        jLabel9.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 13)); // NOI18N
        jLabel9.setText("No. Room");

        NoRoom.setToolTipText("");
        NoRoom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NoRoomActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 13)); // NOI18N
        jLabel10.setText("Type");

        Type.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Standard", "Premium", "Deluxe" }));

        jLabel11.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 13)); // NOI18N
        jLabel11.setText("Price");

        jLabel12.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 13)); // NOI18N
        jLabel12.setText("Your Cash");

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });

        jButtonUsrBooking.setBackground(new java.awt.Color(0, 102, 51));
        jButtonUsrBooking.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        jButtonUsrBooking.setForeground(new java.awt.Color(255, 255, 255));
        jButtonUsrBooking.setText("BOOK NOW");
        jButtonUsrBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonUsrBookingActionPerformed(evt);
            }
        });

        judul1.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        judul1.setText("ROOM PREVIEW");

        FullName.setToolTipText("");
        FullName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FullNameActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 13)); // NOI18N
        jLabel13.setText("Full Name");

        Phone.setToolTipText("");
        Phone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PhoneActionPerformed(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 13)); // NOI18N
        jLabel14.setText("Phone");

        jLabel15.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 13)); // NOI18N
        jLabel15.setText("Check In Date");

        jLabel16.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 13)); // NOI18N
        jLabel16.setText("Check Out Date");

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/img/standard.jpeg"))); // NOI18N

        price.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        price.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(price, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButtonUsrBooking, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 187, Short.MAX_VALUE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel4)
                        .addComponent(judul)
                        .addComponent(jLabel1)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel9)
                                .addComponent(jLabel10))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(Type, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(NoRoom, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(35, 35, 35)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel13)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(FullName, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel14)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(Phone, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(35, 35, 35)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                    .addComponent(jLabel16)
                                    .addGap(18, 18, 18)))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addComponent(judul1)))
                .addContainerGap(40, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(judul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(NoRoom, javax.swing.GroupLayout.DEFAULT_SIZE, 37, Short.MAX_VALUE)
                            .addComponent(jLabel9)
                            .addComponent(FullName, javax.swing.GroupLayout.DEFAULT_SIZE, 37, Short.MAX_VALUE)
                            .addComponent(jLabel13)
                            .addComponent(jLabel15))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(Type, javax.swing.GroupLayout.DEFAULT_SIZE, 37, Short.MAX_VALUE)
                                .addComponent(jLabel10)
                                .addComponent(jLabel14)
                                .addComponent(Phone))
                            .addComponent(jLabel16)
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addComponent(judul1)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addGap(37, 37, 37)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel12))
                                .addGap(18, 18, 18)
                                .addComponent(jButtonUsrBooking, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(price, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(89, 89, 89))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 973, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 706, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    
    
    private void NoRoomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NoRoomActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoRoomActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jButtonUsrBookingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUsrBookingActionPerformed
        doBooking();
    }//GEN-LAST:event_jButtonUsrBookingActionPerformed

    private void FullNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FullNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FullNameActionPerformed

    private void PhoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PhoneActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PhoneActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField FullName;
    private javax.swing.JTextField NoRoom;
    private javax.swing.JTextField Phone;
    private javax.swing.JComboBox<String> Type;
    private javax.swing.JButton jButtonUsrBooking;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JLabel judul;
    private javax.swing.JLabel judul1;
    private javax.swing.JLabel price;
    // End of variables declaration//GEN-END:variables
}
