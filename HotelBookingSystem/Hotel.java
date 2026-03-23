import java.util.ArrayList;

public class Hotel {
    ArrayList<Room> rooms = new ArrayList<>();

    public Hotel() {
        // Initialize rooms
        rooms.add(new Room(101, "Single"));
        rooms.add(new Room(102, "Double"));
        rooms.add(new Room(103, "Deluxe"));
        rooms.add(new Room(104, "Suite"));
    }

    public void viewAvailableRooms() {
        for (Room room : rooms) {
            if (!room.isBooked) {
                room.displayRoom();
            }
        }
    }

    public void bookRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.roomNumber == roomNumber) {
                if (!room.isBooked) {
                    room.bookRoom();
                    System.out.println("✅ Room booked successfully!");
                    return;
                } else {
                    System.out.println("❌ Room already booked.");
                    return;
                }
            }
        }
        System.out.println("❌ Invalid room number.");
    }

    public void cancelBooking(int roomNumber) {
        for (Room room : rooms) {
            if (room.roomNumber == roomNumber) {
                if (room.isBooked) {
                    room.cancelBooking();
                    System.out.println("✅ Booking cancelled.");
                    return;
                } else {
                    System.out.println("❌ Room is not booked.");
                    return;
                }
            }
        }
        System.out.println("❌ Invalid room number.");
    }
}