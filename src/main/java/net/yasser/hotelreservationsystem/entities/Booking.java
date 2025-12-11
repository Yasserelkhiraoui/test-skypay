package net.yasser.hotelreservationsystem.entities;
import java.util.Date;

public class Booking {
    private int bookingId;
    private int userIdSnapshot;
    private int userBalanceSnapshot;
    private int roomNumberSnapshot;
    private RoomType roomTypeSnapshot;
    private int roomPriceSnapshot;

    private Date checkIn;
    private Date checkOut;
    private int totalPrice;
    private long createdAt;

    public Booking(int bookingId, User user, Room room, Date checkIn, Date checkOut, int totalPrice) {
        this.bookingId = bookingId;

        // User snapshot
        this.userIdSnapshot = user.getUserId();
        this.userBalanceSnapshot = user.getBalance();

        // Room snapshot
        this.roomNumberSnapshot = room.getRoomNumber();
        this.roomTypeSnapshot = room.getRoomType();
        this.roomPriceSnapshot = room.getPricePerNight();

        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;

        this.createdAt = System.currentTimeMillis();
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public int getRoomNumberSnapshot() {
        return roomNumberSnapshot;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", userIdSnapshot=" + userIdSnapshot +
                ", userBalanceSnapshot=" + userBalanceSnapshot +
                ", roomNumberSnapshot=" + roomNumberSnapshot +
                ", roomTypeSnapshot=" + roomTypeSnapshot +
                ", roomPriceSnapshot=" + roomPriceSnapshot +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                ", totalPrice=" + totalPrice +
                '}';
    }
}