package Model;

public class Admin extends Akun {
   public Admin() {
      super(0, "", "", (String)null, "Admin");
   }

   public Admin(int id, String username, String password) {
      super(id, username, password, (String)null, "Admin");
   }
}
