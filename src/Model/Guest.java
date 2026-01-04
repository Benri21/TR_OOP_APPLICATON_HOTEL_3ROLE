package Model;


public class Guest extends Akun {
   private String namaLengkap;
   private String noHp;

   public Guest(int id, String password, String nL, String noHp, String nik) {
      super(id, null, password, nik, "GUEST");
      this.namaLengkap = nL;
      this.noHp = noHp;
   }
   
   // Tambahkan ini di dalam class Guest.java
public Guest() {
    super(0, null, null, null, "GUEST"); // Sesuaikan dengan constructor Akun
}

   public String getNamaLengkap() {
      return this.namaLengkap;
   }

   public void setNamaLengkap(String namaLengkap) {
      this.namaLengkap = namaLengkap;
   }

   public String getNoHp() {
      return this.noHp;
   }

   public void setNoHp(String noHp) {
      this.noHp = noHp;
   }
}
