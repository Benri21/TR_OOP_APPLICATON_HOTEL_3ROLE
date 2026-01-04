package Model;


public class Resepsionis extends Akun {
   public Resepsionis(int id, String username, String password) {
      super(id, username, password, (String)null, "Resepsionis");
   }

   public Resepsionis() {
      super(0, "", "", (String)null, "Resepsionis");
   }
}
