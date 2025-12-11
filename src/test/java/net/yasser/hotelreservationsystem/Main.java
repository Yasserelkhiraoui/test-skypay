package net.yasser.hotelreservationsystem;

import net.yasser.hotelreservationsystem.entities.RoomType;
import net.yasser.hotelreservationsystem.service.service;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
        try {
           service service = new service();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            System.out.println("===== HOTEL RESERVATION SYSTEM TEST =====\n");

            // Create 3 rooms
            System.out.println("Creating rooms...");
            service.setRoom(1, RoomType.STANDARD, 1000);
            service.setRoom(2, RoomType.JUNIOR, 2000);
            service.setRoom(3, RoomType.SUITE, 3000);

            // Create 2 users
            System.out.println("Creating users...");
            service.setUser(1, 5000);
            service.setUser(2, 10000);

            System.out.println("\n--- BOOKING TESTS ---\n");

            // Test 1: User 1 tries booking Room 2 from 30/06/2026 to 07/07/2026 (7 nights = 14000)
            System.out.println("1. User 1 → Room 2 (30/06/2026 to 07/07/2026):");
            service.bookRoom(1, 2, sdf.parse("30/06/2026"), sdf.parse("07/07/2026"));

            // Test 2: User 1 tries booking Room 2 from 07/07/2026 to 30/06/2026 (invalid dates)
            System.out.println("\n2. User 1 → Room 2 (07/07/2026 to 30/06/2026) [Invalid dates]:");
            service.bookRoom(1, 2, sdf.parse("07/07/2026"), sdf.parse("30/06/2026"));

            // Test 3: User 1 tries booking Room 1 from 07/07/2026 to 08/07/2026 (1 night = 1000)
            System.out.println("\n3. User 1 → Room 1 (07/07/2026 to 08/07/2026):");
            service.bookRoom(1, 1, sdf.parse("07/07/2026"), sdf.parse("08/07/2026"));

            // Test 4: User 2 tries booking Room 1 from 07/07/2026 to 09/07/2026 (2 nights)
            System.out.println("\n4. User 2 → Room 1 (07/07/2026 to 09/07/2026):");
            service.bookRoom(2, 1, sdf.parse("07/07/2026"), sdf.parse("09/07/2026"));

            // Test 5: User 2 tries booking Room 3 from 07/07/2026 to 08/07/2026 (1 night = 3000)
            System.out.println("\n5. User 2 → Room 3 (07/07/2026 to 08/07/2026):");
            service.bookRoom(2, 3, sdf.parse("07/07/2026"), sdf.parse("08/07/2026"));

            // Test 6: setRoom(1, suite, 10000) - should NOT affect previous bookings
            System.out.println("\n6. Updating Room 1 to SUITE with price 10000:");
            service.setRoom(1, RoomType.SUITE, 10000);
            System.out.println("   Room 1 updated ✔");

            // Print all data
            service.printAll();
            service.printAllUsers();

            System.out.println("\n===== TEST COMPLETED =====");

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}