# Hotel Booking System

A simple command-line hotel room booking system written in Java.

## Project Structure

```
HotelBookingSystem/
├── Main.java      # Main class with user interface
├── Room.java      # Room class representing individual rooms
└── Hotel.java     # Hotel class managing room operations
```

## Features

✅ **View Available Rooms** - Display all unbooked rooms
✅ **Book Room** - Reserve a room by room number
✅ **Cancel Booking** - Cancel an existing booking
✅ **Input Validation** - Handles invalid inputs gracefully
✅ **Simple CLI Interface** - Easy-to-use menu system

## Room Types Available

- **Single** (Room 101)
- **Double** (Room 102)
- **Deluxe** (Room 103)
- **Suite** (Room 104)

## How to Run

### Prerequisites
- Java JDK 8 or higher installed

### Steps
1. Navigate to the project directory:
   ```bash
   cd HotelBookingSystem
   ```

2. Compile the Java files:
   ```bash
   javac *.java
   ```

3. Run the application:
   ```bash
   java Main
   ```

## Usage Guide

### Main Menu
```
===== HOTEL BOOKING SYSTEM =====
1. View Available Rooms
2. Book Room
3. Cancel Booking
4. Exit
```

### Option 1: View Available Rooms
- Shows all rooms that are currently not booked
- Displays room number, type, and status

### Option 2: Book Room
- Prompts for room number to book
- Validates if room exists and is available
- Books the room if available

### Option 3: Cancel Booking
- Prompts for room number to cancel
- Validates if room exists and is booked
- Cancels the booking if applicable

### Option 4: Exit
- Exits the program cleanly

## Example Usage

```
===== HOTEL BOOKING SYSTEM =====
1. View Available Rooms
2. Book Room
3. Cancel Booking
4. Exit
Enter choice: 1

Room No: 101 | Type: Single | Status: Available
Room No: 102 | Type: Double | Status: Available
Room No: 103 | Type: Deluxe | Status: Available
Room No: 104 | Type: Suite | Status: Available

===== HOTEL BOOKING SYSTEM =====
1. View Available Rooms
2. Book Room
3. Cancel Booking
4. Exit
Enter choice: 2
Enter room number: 101
✅ Room booked successfully!

===== HOTEL BOOKING SYSTEM =====
1. View Available Rooms
2. Book Room
3. Cancel Booking
4. Exit
Enter choice: 1

Room No: 102 | Type: Double | Status: Available
Room No: 103 | Type: Deluxe | Status: Available
Room No: 104 | Type: Suite | Status: Available
```

## Error Handling

The system handles various error scenarios:

- **Invalid menu choice**: Shows "❌ Invalid choice."
- **Invalid input type**: Shows "⚠️ Invalid input. Enter a number."
- **Room already booked**: Shows "❌ Room already booked."
- **Room not booked**: Shows "❌ Room is not booked."
- **Invalid room number**: Shows "❌ Invalid room number."

## Code Structure

### Room.java
- Represents individual hotel rooms
- Stores room number, type, and booking status
- Methods: `bookRoom()`, `cancelBooking()`, `displayRoom()`

### Hotel.java
- Manages collection of rooms
- Initializes 4 default rooms on creation
- Methods: `viewAvailableRooms()`, `bookRoom()`, `cancelBooking()`

### Main.java
- Contains the main method and user interface
- Handles user input and menu navigation
- Creates Hotel instance and manages program flow

## Future Enhancements

Potential improvements for future versions:
- Add more room types and quantities
- Implement customer information storage
- Add booking dates and duration
- Create room pricing system
- Add search/filter functionality
- Implement file persistence for bookings
- Add GUI interface
- Support multiple hotels

## Educational Value

This project demonstrates:
- Object-oriented programming concepts
- Class design and relationships
- ArrayList usage
- Input validation and error handling
- Menu-driven CLI applications
- Basic state management

## License

This project is open source and available for educational purposes.

---

**Version**: 1.0  
**Created**: March 23, 2026  
**Status**: Complete and Ready to Use