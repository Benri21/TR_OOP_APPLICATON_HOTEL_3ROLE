package Controller;

import java.awt.Component;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AdminControll {
   Connection con;
   DefaultTableModel dtm;
   String sql;

   public AdminControll() {
      Koneksi db = new Koneksi();
      db.config();
      this.con = Koneksi.con;
      this.dtm = new DefaultTableModel();
   }

   public boolean signUp(String un, String role, String hp, String nik, String pw) {
      boolean status = false;

      try {
         if (this.cekUsernameAda(un)) {
            JOptionPane.showMessageDialog((Component)null, "Username sudah terpakai! Ganti yang lain.");
            return false;
         }

         this.sql = "INSERT INTO tb_user (username, role, no_hp, nik, password) VALUES (?, ?, ?, ?, ?)";
         PreparedStatement pst = this.con.prepareStatement(this.sql);

         try {
            pst.setString(1, un);
            pst.setString(2, role);
            pst.setString(3, hp);
            pst.setString(4, nik);
            pst.setString(5, pw);
            int rowsAffected = pst.executeUpdate();
            status = rowsAffected > 0;
         } catch (Throwable var11) {
            if (pst != null) {
               try {
                  pst.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (pst != null) {
            pst.close();
         }
      } catch (Exception var12) {
         System.out.println("Sign Up Gagal: " + var12.getMessage());
         var12.printStackTrace();
      }

      return status;
   }

   private boolean cekUsernameAda(String username) {
      this.sql = "SELECT * FROM tb_user WHERE username = ?";

      try {
         PreparedStatement pst = this.con.prepareStatement(this.sql);

         boolean var4;
         try {
            pst.setString(1, username);
            ResultSet rsCek = pst.executeQuery();

            try {
               var4 = rsCek.next();
            } catch (Throwable var8) {
               if (rsCek != null) {
                  try {
                     rsCek.close();
                  } catch (Throwable var7) {
                     var8.addSuppressed(var7);
                  }
               }

               throw var8;
            }

            if (rsCek != null) {
               rsCek.close();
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

         return var4;
      } catch (Exception var10) {
         System.out.println("Cek Username Gagal: " + var10.getMessage());
         return false;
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


public int hitungTotalBooking() {
    int total = 0;
    try {
        sql = "SELECT COUNT(*) as total FROM tb_booking";
        Statement stm = con.createStatement();
        ResultSet rs = stm.executeQuery(sql);
        if (rs.next()) {
            total = rs.getInt("total");
        }
    } catch (Exception e) {
        System.out.println("Gagal hitung booking: " + e.getMessage());
    }
    return total;
}
}