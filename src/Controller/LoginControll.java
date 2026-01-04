package Controller;

import Model.Admin;
import Model.Guest;
import Model.Resepsionis;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class LoginControll {
    Statement stm;
    ResultSet res;
    String sql;
    
    public LoginControll(){
        Koneksi db = new Koneksi();
        db.config();
        stm = db.stm;
    }

    
    public boolean cekLoginGuest (String noHp, String pw){
        Guest gs = new Guest();
        gs.setNoHp(noHp);
        gs.setPassword(pw);
        
        
        boolean status = false;
        try {
            sql = "SELECT * FROM tb_user WHERE no_hp = '" + gs.getNoHp() 
                  + "' AND password = '" + gs.getPassword() 
                  + "' AND role = 'Guest'";
            res = stm.executeQuery(sql);
            if (res.next()){ status = true; }
        } catch (Exception e) {
            System.out.println("Login Guest Gagal: " + e.getMessage());
        }
        return status;
    }

    public boolean cekLoginAdmin(String un, String pw) {
        Admin adm = new Admin();
        adm.setUsername(un);
        adm.setPassword(pw);
        
        boolean status = false;
        try {
            sql = "SELECT * FROM tb_user WHERE username = '" + adm.getUsername() 
                  + "' AND password = '" + adm.getPassword() 
                  + "' AND role = 'Admin'";
            res = stm.executeQuery(sql);
            if (res.next()){ status = true; }
        } catch (Exception e) {
            System.out.println("Login Admin Gagal: " + e.getMessage());
        }
        return status;
    }

    public boolean cekLoginResepsionis(String un, String pw) {
        Resepsionis rsp = new Resepsionis();
        rsp.setUsername(un);
        rsp.setPassword(pw);
        
        boolean status = false;
        try {
            sql = "SELECT * FROM tb_user WHERE username = '" + rsp.getUsername() 
                  + "' AND password = '" + rsp.getPassword() 
                  + "' AND role = 'Resepsionis'";
            res = stm.executeQuery(sql);
            if (res.next()){ status = true; }
        } catch (Exception e) {
            System.out.println("Login Resepsionis Gagal: " + e.getMessage());
        }
        return status;
    }

    // ==========================================
    // BAGIAN SIGN IN (DAFTAR AKUN BARU) KHUSUS USER
    // ==========================================
 
    // --- [UPDATE] Tambahkan parameter String namaLengkap ---
    public boolean signUp(String un, String pw, String hp, String nik, String namaLengkap) { 
        
        boolean status = false;
        String fixedRole = "Guest"; 
        
        try {
            if (cekUsernameAda(un)) {
                JOptionPane.showMessageDialog(null, "Username sudah terpakai! Ganti yang lain.");
                return false;
            }

            // --- [UPDATE] Query Insert menyertakan nama_lengkap ---
            // Pastikan kolom di database bernama 'nama_lengkap' (sesuai dump SQL kamu)
            sql = "INSERT INTO tb_user (username, password, no_hp, nik, nama_lengkap, role) VALUES ('"
                    + un + "', '"
                    + pw + "', '"
                    + hp + "', '"
                    + nik + "', '"
                    + namaLengkap + "', '"  // <-- Tambahan Value
                    + fixedRole + "')";
                
            stm.executeUpdate(sql);
            status = true;
            
        } catch (Exception e) {
            System.out.println("Sign Up Gagal: " + e.getMessage());
            e.printStackTrace();
        }
        
        return status;
    }

    public int getUserIdGuest(String noHp, String pw) {
        int userId = -1;
        try {
            sql = "SELECT user_id FROM tb_user WHERE no_hp = '" + noHp + "' AND password = '" + pw + "' AND role = 'Guest'";
            res = stm.executeQuery(sql);
            if (res.next()) {
                userId = res.getInt("user_id");
            }
        } catch (Exception e) {
            System.out.println("Gagal ambil userId: " + e.getMessage());
        }
        return userId;
    }

    public int getUserIdResep(String us, String pw) {
        int userId = -1;
        try {
            sql = "SELECT user_id FROM tb_user WHERE username = '" + us + "' AND password = '" + pw + "' AND role = 'Resepsionis'";
            res = stm.executeQuery(sql);
            if (res.next()) {
                userId = res.getInt("user_id");
            }
        } catch (Exception e) {
            System.out.println("Gagal ambil userId: " + e.getMessage());
        }
        return userId;
    }

    // Method bantuan agar tidak menulis query berulang
    private boolean cekUsernameAda(String username) {
        try {
            String cekSql = "SELECT * FROM tb_user WHERE username = '" + username + "'";
            ResultSet rsCek = stm.executeQuery(cekSql);
            return rsCek.next();
        } catch (Exception e) {
            return false;
        }
    }
}