package Controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Koneksi {
   public static Connection con;
   public static Statement stm;

   public Koneksi() {
   }

   public void config() {
      try {
         String url = "jdbc:mysql://127.0.0.1/db_trpbo";
         String user = "root";
         String pass = "";
         Class.forName("com.mysql.cj.jdbc.Driver");
         con = DriverManager.getConnection(url, user, pass);
         stm = con.createStatement();
         System.out.println("Koneksi Berhasil....");
      } catch (Exception var4) {
         System.out.println("Koneksi Gagal.....");
      }

   }
}
