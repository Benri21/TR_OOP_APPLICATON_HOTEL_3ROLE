package Controller;

import java.awt.Component;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ResepsionisController {
   private Connection con;
   private DefaultTableModel dtm;
   private String sql;

   public ResepsionisController() {
      Koneksi db = new Koneksi();
      db.config();
      this.con = Koneksi.con;
      this.dtm = new DefaultTableModel();
   }

   public DefaultTableModel createTableRoomStatus() {
      this.dtm = new DefaultTableModel();
      this.dtm.addColumn("NO KAMAR");
      this.dtm.addColumn("TIPE ID");
      this.dtm.addColumn("STATUS");
      this.dtm.addColumn("NAMA TIPE");
      this.dtm.addColumn("HARGA DASAR");
      return this.dtm;
   }

   public void tampilkanStatusKamar() {
      try {
         this.dtm.setRowCount(0);
         this.sql = "SELECT r.no_room, r.type_id, r.status, rt.type_name, rt.base_price FROM tb_room r JOIN tb_roomtype rt ON r.type_id = rt.type_id ORDER BY r.no_room";
         Statement stm = this.con.createStatement();

         try {
            ResultSet res = stm.executeQuery(this.sql);

            try {
               while(res.next()) {
                  Object[] obj = new Object[]{res.getString("no_room"), res.getString("type_id"), res.getString("status"), res.getString("type_name"), res.getDouble("base_price")};
                  this.dtm.addRow(obj);
               }
            } catch (Throwable var7) {
               if (res != null) {
                  try {
                     res.close();
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }
               }

               throw var7;
            }

            if (res != null) {
               res.close();
            }
         } catch (Throwable var8) {
            if (stm != null) {
               try {
                  stm.close();
               } catch (Throwable var5) {
                  var8.addSuppressed(var5);
               }
            }

            throw var8;
         }

         if (stm != null) {
            stm.close();
         }
      } catch (Exception var9) {
         System.out.println("Gagal menampilkan status kamar: " + var9.getMessage());
         var9.printStackTrace();
      }

   }

   public DefaultTableModel createTableAllBookings() {
        this.dtm = new DefaultTableModel();
        this.dtm.addColumn("Booking Id");
        this.dtm.addColumn("Room");
        this.dtm.addColumn("Full Name");
        this.dtm.addColumn("NIK");
        this.dtm.addColumn("Checkin Date");
        this.dtm.addColumn("Check Out");
        this.dtm.addColumn("Status");
        return this.dtm;
    }

   public void tampilkanAllBookings() {
    if (this.dtm == null) return;
    this.dtm.setRowCount(0); 

    // 1. PERBAIKAN: TAMBAHKAN KOLOM b.check_in_date KE DALAM SELECT
    this.sql = "SELECT b.booking_id, b.no_room, u.nama_lengkap, u.nik, b.check_in_date, b.check_out_date, b.booking_status " + // 👈 FIX DISINI
               "FROM tb_booking b " +
               "LEFT JOIN tb_user u ON b.user_id = u.user_id " + 
               "WHERE b.booking_status IN ('Pending', 'Approved') " +
               "ORDER BY b.booking_id DESC";

    try {
        Statement stm = this.con.createStatement();
        ResultSet res = stm.executeQuery(this.sql);

        while(res.next()) {

            Object[] obj = new Object[]{
                res.getInt("booking_id"), 
                res.getString("no_room"),
                res.getString("nama_lengkap"),
                res.getString("nik"),
                res.getDate("check_in_date"),
                res.getDate("check_out_date"),
                res.getString("booking_status")
            };
            this.dtm.addRow(obj);
        }
        if(res != null) res.close();
        if(stm != null) stm.close();
    } catch (Exception e) {
        System.out.println("Gagal load history: " + e.getMessage());
        e.printStackTrace(); 
    }
}
  public boolean aproveBooking(int bookingId, double bayar) { 
    try {
       
        this.sql = "SELECT no_room, booking_status FROM tb_booking WHERE booking_id = ?";
        String noRoom = null;
        String statusSaatIni = null;
        
        PreparedStatement pst = this.con.prepareStatement(this.sql);
        pst.setInt(1, bookingId);
        ResultSet res = pst.executeQuery();

        if (res.next()) {
            noRoom = res.getString("no_room");
            statusSaatIni = res.getString("booking_status");
        } else {
            JOptionPane.showMessageDialog((Component)null, "Booking ID tidak ditemukan.");
            return false;
        }
        res.close();
        pst.close();

        // Validasi Status (Bisa dipertahankan jika Approval hanya untuk status Pending)
        if (!statusSaatIni.equalsIgnoreCase("Pending")) {
            JOptionPane.showMessageDialog((Component)null, "Status bukan Pending (Saat ini: " + statusSaatIni + ")");
            return false;
        }
        
        // 1. Update Status Booking
        this.sql = "UPDATE tb_booking SET booking_status = 'Approved' WHERE booking_id = ?";
        pst = this.con.prepareStatement(this.sql);
        pst.setInt(1, bookingId);
        pst.executeUpdate();
        pst.close();

        // 2. Update Status Kamar
        if (noRoom != null) {
            this.sql = "UPDATE tb_room SET status = 'Booked' WHERE no_room = ?";
            pst = this.con.prepareStatement(this.sql);
            pst.setString(1, noRoom);
            pst.executeUpdate();
            pst.close();
        }

        JOptionPane.showMessageDialog((Component)null, "SUKSES! Booking Approved.");
        return true;


    } catch (Exception e) {
        System.out.println("Error Approve: " + e.getMessage());
        e.printStackTrace();
        return false;
    }
}

public boolean batalkanBooking(int bookingId) {
    try {
        // [FIX] Ganti 'room_id' jadi 'no_room'
        String sqlCari = "SELECT no_room, booking_status FROM tb_booking WHERE booking_id = ?";
        PreparedStatement pst = this.con.prepareStatement(sqlCari);
        pst.setInt(1, bookingId);
        ResultSet res = pst.executeQuery();
        
        String noRoom = null;
        String statusSaatIni = "";
        
        if (res.next()) {
            noRoom = res.getString("no_room"); // [FIX] Ambil no_room
            statusSaatIni = res.getString("booking_status");
        } else {
            return false;
        }
        res.close();
        pst.close();
        
        if(statusSaatIni.equalsIgnoreCase("Canceled")){
             return false;
        }

        // 1. Update Status Booking -> Canceled
        String sqlUpdateBooking = "UPDATE tb_booking SET booking_status = 'Canceled' WHERE booking_id = ?";
        pst = this.con.prepareStatement(sqlUpdateBooking);
        pst.setInt(1, bookingId);
        int row = pst.executeUpdate();
        pst.close();

        if (row > 0) {
            // 2. Update Status Kamar -> Available
            if (noRoom != null) {
                String sqlUpdateRoom = "UPDATE tb_room SET status = 'Available' WHERE no_room = ?";
                pst = this.con.prepareStatement(sqlUpdateRoom);
                pst.setString(1, noRoom);
                pst.executeUpdate();
                pst.close();
            }
            return true;
        }
        return false;

    } catch (Exception e) {
        System.out.println("Error Cancel: " + e.getMessage());
        e.printStackTrace();
        return false;
    }
}

   public boolean checkIn(int bookingId, String noRoom) {
      try {
         this.sql = "UPDATE tb_booking SET booking_status = 'CheckedIn' WHERE booking_id = ?";
         PreparedStatement pst = this.con.prepareStatement(this.sql);

         try {
            pst.setInt(1, bookingId);
            pst.executeUpdate();
         } catch (Throwable var9) {
            if (pst != null) {
               try {
                  pst.close();
               } catch (Throwable var7) {
                  var9.addSuppressed(var7);
               }
            }

            throw var9;
         }

         if (pst != null) {
            pst.close();
         }

         this.sql = "UPDATE tb_room SET status = 'Occupied' WHERE no_room = ?";
         pst = this.con.prepareStatement(this.sql);

         try {
            pst.setString(1, noRoom);
            pst.executeUpdate();
         } catch (Throwable var8) {
            if (pst != null) {
               try {
                  pst.close();
               } catch (Throwable var6) {
                  var8.addSuppressed(var6);
               }
            }

            throw var8;
         }

         if (pst != null) {
            pst.close();
         }

         JOptionPane.showMessageDialog((Component)null, "Check-in berhasil untuk Booking ID " + bookingId);
         return true;
      } catch (Exception var10) {
         System.out.println("Gagal Check-in: " + var10.getMessage());
         var10.printStackTrace();
         return false;
      }
   }

   public boolean checkOut(int bookingId, String noRoom) {
      try {
         this.sql = "UPDATE tb_booking SET booking_status = 'CheckedOut' WHERE booking_id = ?";
         PreparedStatement pst = this.con.prepareStatement(this.sql);

         try {
            pst.setInt(1, bookingId);
            pst.executeUpdate();
         } catch (Throwable var9) {
            if (pst != null) {
               try {
                  pst.close();
               } catch (Throwable var7) {
                  var9.addSuppressed(var7);
               }
            }

            throw var9;
         }

         if (pst != null) {
            pst.close();
         }

         this.sql = "UPDATE tb_room SET status = 'Available' WHERE no_room = ?";
         pst = this.con.prepareStatement(this.sql);

         try {
            pst.setString(1, noRoom);
            pst.executeUpdate();
         } catch (Throwable var8) {
            if (pst != null) {
               try {
                  pst.close();
               } catch (Throwable var6) {
                  var8.addSuppressed(var6);
               }
            }

            throw var8;
         }

         if (pst != null) {
            pst.close();
         }

         JOptionPane.showMessageDialog((Component)null, "Check-out berhasil untuk Booking ID " + bookingId);
         return true;
      } catch (Exception var10) {
         System.out.println("Gagal Check-out: " + var10.getMessage());
         var10.printStackTrace();
         return false;
      }
   }
   
   // Method untuk menyiapkan header tabel Check Out
    public DefaultTableModel createTableCheckOut() {
        this.dtm = new DefaultTableModel();
        this.dtm.addColumn("Booking Id");
        this.dtm.addColumn("Room");
        this.dtm.addColumn("NIK");
        this.dtm.addColumn("Checkin Date");
        this.dtm.addColumn("Check Out");
        this.dtm.addColumn("Status");
        return this.dtm;
    }

    // Method untuk menampilkan data booking yang statusnya 'CheckedIn'
    public void tampilkanDataCheckOut() {
        if (this.dtm == null) return;
        this.dtm.setRowCount(0); 

        // Query untuk mengambil data booking yang statusnya 'CheckedIn'
        this.sql = "SELECT b.booking_id, b.no_room, u.nama_lengkap, u.nik, b.check_in_date, b.check_out_date, b.booking_status " +
                   "FROM tb_booking b " +
                   "LEFT JOIN tb_user u ON b.user_id = u.user_id " +
                   "WHERE b.booking_status = 'CheckedIn' " + // 👈 Filter utamanya di sini
                   "ORDER BY b.check_in_date ASC";

        try {
            Statement stm = this.con.createStatement();
            ResultSet res = stm.executeQuery(this.sql);

            while(res.next()) {
                Object[] obj = new Object[]{
                    res.getInt("booking_id"),
                    res.getString("no_room"),
                    res.getString("nik"),
                    res.getDate("check_in_date"),
                    res.getDate("check_out_date"),
                    res.getString("booking_status")
                };
                this.dtm.addRow(obj);
            }
            if(res != null) res.close();
            if(stm != null) stm.close();
        } catch (Exception e) {
            System.out.println("Gagal load data Check Out: " + e.getMessage());
            e.printStackTrace();
        }
    }

   private void catatPembayaran(int bookingId, double amount, String method) {
      String paymentDate = LocalDate.now().toString();
      this.sql = "INSERT INTO tb_transaction (booking_id, payment_amount, payment_method, payment_date) VALUES (?, ?, ?, ?)";

      try {
         PreparedStatement pst = this.con.prepareStatement(this.sql);

         try {
            pst.setInt(1, bookingId);
            pst.setDouble(2, amount);
            pst.setString(3, method);
            pst.setString(4, paymentDate);
            pst.executeUpdate();
         } catch (Throwable var10) {
            if (pst != null) {
               try {
                  pst.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (pst != null) {
            pst.close();
         }
      } catch (Exception var11) {
         System.out.println("Gagal mencatat transaksi: " + var11.getMessage());
         var11.printStackTrace();
      }

   }

   public DefaultTableModel createTableTransaction() {
      this.dtm = new DefaultTableModel();
      this.dtm.addColumn("ID TRANSAKSI");
      this.dtm.addColumn("ID BOOKING");
      this.dtm.addColumn("JUMLAH BAYAR");
      this.dtm.addColumn("METODE BAYAR");
      this.dtm.addColumn("TANGGAL BAYAR");
      return this.dtm;
   }

   public void tampilkanDataTransaksi(int bookingId) {
      try {
         this.dtm.setRowCount(0);
         this.sql = "SELECT * FROM tb_transaction WHERE booking_id = ?";
         PreparedStatement pst = this.con.prepareStatement(this.sql);

         try {
            pst.setInt(1, bookingId);
            ResultSet res = pst.executeQuery();

            try {
               while(res.next()) {
                  Object[] obj = new Object[]{res.getInt("transaction_id"), res.getInt("booking_id"), res.getDouble("payment_amount"), res.getString("payment_method"), res.getString("payment_date")};
                  this.dtm.addRow(obj);
               }
            } catch (Throwable var8) {
               if (res != null) {
                  try {
                     res.close();
                  } catch (Throwable var7) {
                     var8.addSuppressed(var7);
                  }
               }

               throw var8;
            }

            if (res != null) {
               res.close();
            }
         } catch (Throwable var9) {
            if (pst != null) {
               try {
                  pst.close();
               } catch (Throwable var6) {
                  var9.addSuppressed(var6);
               }
            }

            throw var9;
         }

         if (pst != null) {
            pst.close();
         }
      } catch (Exception var10) {
         System.out.println("Gagal menampilkan data transaksi: " + var10.getMessage());
         var10.printStackTrace();
      }

   }
    public int hitungTotalGuest() {
    int total = 0;
    try {
        sql = "SELECT COUNT(*) as total FROM tb_user WHERE role = 'Guest'";
        Statement stm = con.createStatement();
        ResultSet rs = stm.executeQuery(sql);
        if (rs.next()) {
            total = rs.getInt("total");
        }
    } catch (Exception e) {
        System.out.println("Gagal hitung guest: " + e.getMessage());
    }
    return total;
}

public int hitungKamarAvailable() {
    int total = 0;
    try {
        sql = "SELECT COUNT(*) as total FROM tb_room WHERE status = 'Available'";
        Statement stm = con.createStatement();
        ResultSet rs = stm.executeQuery(sql);
        if (rs.next()) {
            total = rs.getInt("total");
        }
    } catch (Exception e) {
        System.out.println("Gagal hitung kamar: " + e.getMessage());
    }
    return total;
}


public int hitungSemuaKamar() {
    int total = 0;
    try {
        // Query tanpa WHERE status, jadi menghitung semua baris di tb_room
        sql = "SELECT COUNT(*) as total FROM tb_room"; 
        Statement stm = con.createStatement();
        ResultSet rs = stm.executeQuery(sql);
        if (rs.next()) {
            total = rs.getInt("total");
        }
    } catch (Exception e) {
        System.out.println("Gagal hitung total kamar: " + e.getMessage());
    }
    return total;
}
   public DefaultTableModel getTableModel() {
      return this.dtm;
   }
   
   // Method untuk menyiapkan header tabel History
public DefaultTableModel createTableHistory() {
    this.dtm = new DefaultTableModel();
    this.dtm.addColumn("Booking Id");
    this.dtm.addColumn("Room");
    this.dtm.addColumn("Full Name");
    this.dtm.addColumn("NIK");
    this.dtm.addColumn("Checkin Date");
    this.dtm.addColumn("Checkout Date");
    this.dtm.addColumn("Status"); 
    return this.dtm;
}

public DefaultTableModel createTableCheckIn() {
    this.dtm = new DefaultTableModel();
    this.dtm.addColumn("Booking Id");
    this.dtm.addColumn("Room");
    this.dtm.addColumn("NIK");
    this.dtm.addColumn("Checkin Date");
    this.dtm.addColumn("Checkout Date");
    this.dtm.addColumn("Status");
    return this.dtm;
}

public void tampilkanDataCheckIn() {
    if (this.dtm == null) return;
    this.dtm.setRowCount(0);

    this.sql = "SELECT b.booking_id, b.no_room, u.nama_lengkap, u.nik, b.check_in_date, b.check_out_date, b.booking_status " +
               "FROM tb_booking b " +
               "LEFT JOIN tb_user u ON b.user_id = u.user_id " +
               "WHERE b.booking_status = 'Approved' " +
               "ORDER BY b.check_in_date ASC";

    try {
        Statement stm = this.con.createStatement();
        ResultSet res = stm.executeQuery(this.sql);

        while(res.next()) {
            Object[] obj = new Object[]{
                res.getInt("booking_id"),
                res.getString("no_room"),
                res.getString("nik"),
                res.getDate("check_in_date"),
                res.getDate("check_out_date"),
                res.getString("booking_status")
            };
            this.dtm.addRow(obj);
        }

        if(res != null) res.close();
        if(stm != null) stm.close();
    } catch (Exception e) {
        System.out.println("Gagal load CheckIn: " + e.getMessage());
        e.printStackTrace();
    }
}



// Method untuk menampilkan data booking yang sudah diproses (CheckedIn, CheckedOut, Canceled)
public void tampilkanDataHistory() {
    if (this.dtm == null) return;
    this.dtm.setRowCount(0); 

    // Query untuk mengambil data booking yang statusnya sudah diproses
    this.sql = "SELECT b.booking_id, b.no_room, u.nama_lengkap, u.nik, b.check_in_date, b.check_out_date, b.booking_status " +
               "FROM tb_booking b " +
               "LEFT JOIN tb_user u ON b.user_id = u.user_id " +
               "WHERE b.booking_status IN ('CheckedIn', 'CheckedOut', 'Canceled') " + 
               "ORDER BY b.booking_id DESC";

    try {
        Statement stm = this.con.createStatement();
        ResultSet res = stm.executeQuery(this.sql);

        while(res.next()) {
            Object[] obj = new Object[]{
                res.getInt("booking_id"),
                res.getString("no_room"),
                res.getString("nama_lengkap"),
                res.getString("nik"),
                res.getDate("check_in_date"),
                res.getDate("check_out_date"),
                res.getString("booking_status")
            };
            this.dtm.addRow(obj);
        }
        if(res != null) res.close();
        if(stm != null) stm.close();
    } catch (Exception e) {
        System.out.println("Gagal load data History: " + e.getMessage());
        e.printStackTrace();
    }
}
public void setTableModel(DefaultTableModel model) {
    this.dtm = model;
}
}