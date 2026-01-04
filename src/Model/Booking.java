package Model;

public class Booking {
   private int bookingId;
   private int userId;
   private String noRoom;
   private String checkInDate;
   private String checkOutDate;
   private double totalPrice;
   private double priceAtBooking;
   private String bookingStatus;

   public Booking() {
   }

   public int getBookingId() {
      return this.bookingId;
   }

   public void setBookingId(int bookingId) {
      this.bookingId = bookingId;
   }

   public int getUserId() {
      return this.userId;
   }

   public void setUserId(int userId) {
      this.userId = userId;
   }

   public String getNoRoom() {
      return this.noRoom;
   }

   public void setNoRoom(String noRoom) {
      this.noRoom = noRoom;
   }

   public String getCheckInDate() {
      return this.checkInDate;
   }

   public void setCheckInDate(String checkInDate) {
      this.checkInDate = checkInDate;
   }

   public String getCheckOutDate() {
      return this.checkOutDate;
   }

   public void setCheckOutDate(String checkOutDate) {
      this.checkOutDate = checkOutDate;
   }

   public double getTotalPrice() {
      return this.totalPrice;
   }

   public void setTotalPrice(double totalPrice) {
      this.totalPrice = totalPrice;
   }

   public double getPriceAtBooking() {
      return this.priceAtBooking;
   }

   public void setPriceAtBooking(double priceAtBooking) {
      this.priceAtBooking = priceAtBooking;
   }

   public String getBookingStatus() {
      return this.bookingStatus;
   }

   public void setBookingStatus(String bookingStatus) {
      this.bookingStatus = bookingStatus;
   }
}
