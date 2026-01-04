package Model;

public class Room {
   private String noRoom;
   private String typeId;
   private String status;
   private String kondisi;

   public Room(String noRoom, String typeId, String status) {
      this.noRoom = noRoom;
      this.typeId = typeId;
      this.status = status;
   }

   public Room() {
   }

    public String getKondisi() {
        return kondisi;
    }

    public void setKondisi(String kondisi) {
        this.kondisi = kondisi;
    }

   public String getNoRoom() {
      return this.noRoom;
   }

   public void setNoRoom(String noRoom) {
      this.noRoom = noRoom;
   }

   public String getTypeId() {
      return this.typeId;
   }

   public void setTypeId(String typeId) {
      this.typeId = typeId;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String status) {
      this.status = status;
   }
}
