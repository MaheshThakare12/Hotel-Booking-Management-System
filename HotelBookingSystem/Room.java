public class Room {
    int roomNumber;
    String type;
    boolean isBooked;

    public Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isBooked = false;
    }

    public void bookRoom() {
        isBooked = true;
    }

    public void cancelBooking() {
        isBooked = false;
    }

    public void displayRoom() {
        System.out.println("Room No: " + roomNumber +
                " | Type: " + type +
                " | Status: " + (isBooked ? "Booked" : "Available"));
    }
}