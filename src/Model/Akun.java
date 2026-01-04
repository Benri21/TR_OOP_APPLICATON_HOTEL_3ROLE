package Model;

public class Akun {
   private int id;
   private String username;
   private String password;
   private String nik;
   private String role;

   public Akun(int id, String username, String passwoard, String nik, String role) {
      this.id = id;
      this.username = username;
      this.password = passwoard;
      this.nik = nik;
      this.role = role;
   }

   public int getId() {
      return this.id;
   }

   public void setId(int id) {
      this.id = id;
   }

   public String getUsername() {
      return this.username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public String getPassword() {
      return this.password;
   }

   public void setPassword(String passwoard) {
      this.password = passwoard;
   }

   public String getRole() {
      return this.role;
   }

   public void setRole(String role) {
      this.role = role;
   }

   public String getNik() {
      return this.nik;
   }

   public void setNik(String nik) {
      this.nik = nik;
   }
}

    

