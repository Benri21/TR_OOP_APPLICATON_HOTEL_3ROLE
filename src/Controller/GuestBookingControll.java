package Controller;

import java.awt.Component;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class GuestBookingControll {
    private Connection con;
    private DefaultTableModel dtm;
    private String sql;
    private final int userId;

    public GuestBookingControll(int userId) {
        Koneksi db = new Koneksi();
        db.config();
        this.con = Koneksi.con;
        this.dtm = new DefaultTableModel();
        this.userId = userId;
    }

    // ... (method createTableAvailableRoom, tampilkanKamarTersedia, getBasePrice TETAP SAMA) ...
    // Langsung copy paste bagian atas yang tidak berubah, saya hanya tulis method yang BERUBAH di bawah ini:

    public DefaultTableModel createTableAvailableRoom() {
        this.dtm = new DefaultTableModel();
        this.dtm.addColumn("NO KAMAR");
        this.dtm.addColumn("TIPE ID");
        this.dtm.addColumn("NAMA TIPE");
        this.dtm.addColumn("HARGA/MALAM");
        this.dtm.addColumn("FASILITAS");
        return this.dtm;
    }

    public void tampilkanKamarTersedia() {
        try {
            this.dtm.setRowCount(0);
            this.sql = "SELECT r.no_room, r.type_id, rt.type_name, rt.base_price, rt.facility FROM tb_room r JOIN tb_roomtype rt ON r.type_id = rt.type_id WHERE r.status = 'Available'";
            Statement stm = this.con.createStatement();
            ResultSet res = stm.executeQuery(this.sql);
            while(res.next()) {
                Object[] obj = new Object[]{res.getString("no_room"), res.getString("type_id"), res.getString("type_name"), res.getDouble("base_price"), res.getString("facility")};
                this.dtm.addRow(obj);
            }
        } catch (Exception var9) {
            System.out.println("Gagal menampilkan kamar tersedia: " + var9.getMessage());
            var9.printStackTrace();
        }
    }

    private double getBasePrice(String noRoom) {
        this.sql = "SELECT rt.base_price FROM tb_room r JOIN tb_roomtype rt ON r.type_id = rt.type_id WHERE r.no_room = ?";
        try {
            PreparedStatement pst = this.con.prepareStatement(this.sql);
            pst.setString(1, noRoom);
            ResultSet res = pst.executeQuery();
            if (res.next()) {
                return res.getDouble("base_price");
            }
        } catch (Exception var10) {
            System.out.println("Gagal ambil harga: " + var10.getMessage());
        }
        return 0.0;
    }
    
    public double getBasePricePublic(String noRoom) {
        return getBasePrice(noRoom);
    }

    // --- PERUBAHAN UTAMA DI SINI (Menambahkan parameter fullName) ---
    public boolean buatBooking(String noRoom, String fullName, LocalDate checkIn, LocalDate checkOut) {
        if (!checkIn.isAfter(checkOut) && !checkIn.isEqual(checkOut) && !checkIn.isBefore(LocalDate.now())) {
            long days = ChronoUnit.DAYS.between(checkIn, checkOut);
            double basePrice = this.getBasePrice(noRoom);
            
            if (basePrice == 0.0) {
                JOptionPane.showMessageDialog((Component)null, "Kamar tidak ditemukan atau harga 0.");
                return false;
            } else {
                double totalPrice = basePrice * (double)days;
                String bookingStatus = "Pending";

                try {
                    this.con.setAutoCommit(false);
                    
                    // Update SQL Query untuk menyertakan full_name
                    this.sql = "INSERT INTO tb_booking (user_id, no_room, full_name, check_in_date, check_out_date, total_price, price_at_booking, booking_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                    PreparedStatement pst = this.con.prepareStatement(this.sql);

                    pst.setInt(1, this.userId);
                    pst.setString(2, noRoom);
                    pst.setString(3, fullName); // Set Full Name di sini
                    pst.setString(4, checkIn.toString());
                    pst.setString(5, checkOut.toString());
                    pst.setDouble(6, totalPrice);
                    pst.setDouble(7, basePrice);
                    pst.setString(8, bookingStatus);
                    
                    pst.executeUpdate();
                    pst.close();

                    // Update status kamar menjadi Booked
                    this.sql = "UPDATE tb_room SET status = 'Booked' WHERE no_room = ?";
                    pst = this.con.prepareStatement(this.sql);
                    pst.setString(1, noRoom);
                    pst.executeUpdate();
                    pst.close();

                    this.con.commit();
                    JOptionPane.showMessageDialog((Component)null, "Booking berhasil! Total biaya: " + totalPrice + " untuk " + days + " malam.");
                    return true;
                    
                } catch (Exception var32) {
                    try {
                        this.con.rollback();
                    } catch (Exception var27) {}

                    System.out.println("Gagal membuat booking: " + var32.getMessage());
                    var32.printStackTrace();
                    return false;
                } finally {
                    try {
                        this.con.setAutoCommit(true);
                    } catch (Exception var26) {}
                }
            }
        } else {
            JOptionPane.showMessageDialog((Component)null, "Tanggal Check-in/Check-out tidak valid.");
            return false;
        }
    }

    // ... (Sisa method ke bawah seperti createTableMyBooking, dll biarkan SAMA) ...
    public DefaultTableModel createTableMyBooking() {
        this.dtm = new DefaultTableModel();
        this.dtm.addColumn("ID BOOKING");
        this.dtm.addColumn("NO KAMAR");
        this.dtm.addColumn("CHECK IN");
        this.dtm.addColumn("CHECK OUT");
        this.dtm.addColumn("TOTAL BIAYA");
        this.dtm.addColumn("STATUS");
        return this.dtm;
    }

    public void tampilkanMyBooking() {
        try {
            this.dtm.setRowCount(0);
            this.sql = "SELECT booking_id, no_room, check_in_date, check_out_date, total_price, booking_status FROM tb_booking WHERE user_id = ? ORDER BY booking_id DESC";
            PreparedStatement pst = this.con.prepareStatement(this.sql);
            pst.setInt(1, this.userId);
            ResultSet res = pst.executeQuery();
            while(res.next()) {
                Object[] obj = new Object[]{
                    res.getInt("booking_id"), 
                    res.getString("no_room"), 
                    res.getString("check_in_date"), 
                    res.getString("check_out_date"), 
                    res.getDouble("total_price"), 
                    res.getString("booking_status")
                };
                this.dtm.addRow(obj);
            }
        } catch (Exception var9) {
            System.out.println("Gagal menampilkan booking aktif: " + var9.getMessage());
            var9.printStackTrace();
        }
    }

    public boolean batalkanMyBooking(int bookingId) {
        String roomId = null;
        String statusSaatIni = null;

        try {
            this.con.setAutoCommit(false);
            this.sql = "SELECT no_room, booking_status FROM tb_booking WHERE booking_id = ? AND user_id = ?";
            PreparedStatement pst = this.con.prepareStatement(this.sql);
            pst.setInt(1, bookingId);
            pst.setInt(2, this.userId);
            ResultSet res = pst.executeQuery();

            if (!res.next()) {
                JOptionPane.showMessageDialog((Component)null, "Booking ID tidak ditemukan atau bukan milik Anda.");
                return false;
            }

            roomId = res.getString("no_room");
            statusSaatIni = res.getString("booking_status");
            pst.close();

            if (!"Pending".equalsIgnoreCase(statusSaatIni)) {
                JOptionPane.showMessageDialog((Component)null, "Booking hanya bisa dibatalkan jika status 'Pending'.");
                return false;
            }

            this.sql = "UPDATE tb_booking SET booking_status = 'Canceled' WHERE booking_id = ?";
            pst = this.con.prepareStatement(this.sql);
            pst.setInt(1, bookingId);
            pst.executeUpdate();
            pst.close();

            this.sql = "UPDATE tb_room SET status = 'Available' WHERE no_room = ?";
            pst = this.con.prepareStatement(this.sql);
            pst.setString(1, roomId);
            pst.executeUpdate();
            pst.close();

            this.con.commit();
            JOptionPane.showMessageDialog((Component)null, "Booking ID " + bookingId + " berhasil dibatalkan.");
            return true;
        } catch (Exception var36) {
            try { this.con.rollback(); } catch (Exception var27) {}
            System.out.println("Gagal membatalkan booking: " + var36.getMessage());
            return false;
        } finally {
            try { this.con.setAutoCommit(true); } catch (Exception var26) {}
        }
    }

    public DefaultTableModel getTableModel() {
        return this.dtm;
    }
}