package Controller;

import Model.Room;
import Model.RoomType;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class RoomController {
    private Connection con;
    private DefaultTableModel dtm;

    public RoomController() {
         Koneksi db = new Koneksi();
         db.config();
         this.con = Koneksi.con;
    }

    public DefaultTableModel createTableRoom() {
        dtm = new DefaultTableModel();
        dtm.addColumn("NO KAMAR");
        dtm.addColumn("TIPE");
        dtm.addColumn("STATUS");
        dtm.addColumn("HARGA");
        dtm.addColumn("FASILITAS (TIPE)"); 
        dtm.addColumn("KONDISI (KAMAR)");  
        dtm.addColumn("TYPE ID");
        return dtm;
    }

    public void tampilkanRoom() {
        if (dtm == null) return;
        dtm.setRowCount(0);
        
    
        String sql = "SELECT r.no_room, rt.type_name, r.status, rt.base_price, rt.facility, r.kondisi, r.type_id " +
                     "FROM tb_room r " +
                     "JOIN tb_roomtype rt ON r.type_id = rt.type_id";

        try (Statement stm = con.createStatement();
             ResultSet res = stm.executeQuery(sql)) {

            while (res.next()) {
                Object[] obj = new Object[7]; 
                obj[0] = res.getString("no_room");
                obj[1] = res.getString("type_name");
                obj[2] = res.getString("status");
                obj[3] = res.getDouble("base_price");
                obj[4] = res.getString("facility"); 
                
                String k = res.getString("kondisi");
                obj[5] = (k == null || k.isEmpty()) ? "Baik" : k; 
                
                obj[6] = res.getString("type_id");  
                dtm.addRow(obj);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean tambahKamar(Room kmr) {
     
        String sql = "INSERT INTO tb_room (no_room, type_id, status, kondisi) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, kmr.getNoRoom());
            pst.setString(2, kmr.getTypeId());
            pst.setString(3, kmr.getStatus());
            pst.setString(4, kmr.getKondisi()); 
            pst.executeUpdate();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal tambah: " + e.getMessage());
            return false;
        }
    }

    public boolean ubahKamar(Room kmr) {
        // Update kolom 'kondisi'
        String sql = "UPDATE tb_room SET type_id=?, status=?, kondisi=? WHERE no_room=?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, kmr.getTypeId());
            pst.setString(2, kmr.getStatus());
            pst.setString(3, kmr.getKondisi()); // Update kondisi
            pst.setString(4, kmr.getNoRoom());
            pst.executeUpdate();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal update: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusKamar(String noRoom) {
        String sql = "DELETE FROM tb_room WHERE no_room=?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, noRoom);
            pst.executeUpdate();
            return true;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal hapus: " + e.getMessage());
            return false;
        }
    }
}