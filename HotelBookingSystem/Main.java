import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        while (true) {
            System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("⚠️ Invalid input. Enter a number.");
                sc.next(); // clear input
                continue;
            }

            switch (choice) {
                case 1:
                    hotel.viewAvailableRooms();
                    break;

                case 2:
                    System.out.print("Enter room number: ");
                    hotel.bookRoom(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter room number: ");
                    hotel.cancelBooking(sc.nextInt());
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }
    }
}