package net.yasser.hotelreservationsystem.service;

import net.yasser.hotelreservationsystem.entities.Booking;
import net.yasser.hotelreservationsystem.entities.Room;
import net.yasser.hotelreservationsystem.entities.RoomType;
import net.yasser.hotelreservationsystem.entities.User;

import java.util.ArrayList;
import java.util.Date;

public class service {


        private ArrayList<Room> rooms = new ArrayList<>();
        private ArrayList<User> users = new ArrayList<>();
        private ArrayList<Booking> bookings = new ArrayList<>();

        private int bookingCounter = 1;

        public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
            Room existing = getRoomByNumber(roomNumber);

            if (existing == null) {
                Room room = new Room(roomNumber, roomType, roomPricePerNight);
                rooms.add(room);
            } else {
                existing.setRoomType(roomType);
                existing.setPricePerNight(roomPricePerNight);
            }
        }

        public void setUser(int userId, int balance) {
            User existing = getUserById(userId);

            if (existing == null) {
                User user = new User(userId, balance);
                users.add(user);
            } else {
                existing.setBalance(balance);
            }
        }

        public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
            try {
                if (checkOut.before(checkIn)) {
                    throw new Exception("Invalid date range: checkOut < checkIn");
                }

                User user = getUserById(userId);
                if (user == null) throw new Exception("User not found");

                Room room = getRoomByNumber(roomNumber);
                if (room == null) throw new Exception("Room not found");

                if (!isRoomAvailable(roomNumber, checkIn, checkOut)) {
                    throw new Exception("Room is already booked during this period");
                }

                int nights = calculateNights(checkIn, checkOut);
                int totalPrice = nights * room.getPricePerNight();

                if (user.getBalance() < totalPrice) {
                    throw new Exception("Not enough balance");
                }

                user.setBalance(user.getBalance() - totalPrice);

                Booking booking = new Booking(
                        bookingCounter++,
                        user,
                        room,
                        checkIn,
                        checkOut,
                        totalPrice
                );

                bookings.add(booking);

                System.out.println("Booking successful ✔");
            } catch (Exception e) {
                System.out.println("Booking failed ✘ : " + e.getMessage());
            }
        }

        private boolean isRoomAvailable(int roomNumber, Date checkIn, Date checkOut) {
            for (Booking b : bookings) {
                if (b.getRoomNumberSnapshot() == roomNumber) {
                    Date in = b.getCheckIn();
                    Date out = b.getCheckOut();

                    if (!(checkOut.compareTo(in) <= 0 || checkIn.compareTo(out) >= 0)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public void printAll() {
            System.out.println("\n=== ROOMS (Newest first) ===");
            for (int i = rooms.size() - 1; i >= 0; i--) {
                System.out.println(rooms.get(i));
            }

            System.out.println("\n=== BOOKINGS (Newest first) ===");
            bookings.stream()
                    .sorted((a, b) -> Long.compare(b.getCreatedAt(), a.getCreatedAt()))
                    .forEach(System.out::println);
        }

        public void printAllUsers() {
            System.out.println("\n=== USERS (Newest first) ===");
            for (int i = users.size() - 1; i >= 0; i--) {
                System.out.println(users.get(i));
            }
        }

        private Room getRoomByNumber(int number) {
            for (Room r : rooms) {
                if (r.getRoomNumber() == number) return r;
            }
            return null;
        }

        private User getUserById(int id) {
            for (User u : users) {
                if (u.getUserId() == id) return u;
            }
            return null;
        }

        private int calculateNights(Date checkIn, Date checkOut) {
            long diff = checkOut.getTime() - checkIn.getTime();
            return (int) (diff / (1000 * 60 * 60 * 24));
        }
    }