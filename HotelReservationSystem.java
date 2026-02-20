import java.util.*;

// Room class
class Room {
    int roomNumber;
    String category;
    double price;
    boolean isAvailable;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isAvailable = true;
    }
}

// Reservation class
class Reservation {
    int reservationId;
    String guestName;
    Room room;

    public Reservation(int reservationId, String guestName, Room room) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.room = room;
    }
}

// Hotel class
class Hotel {
    List<Room> rooms = new ArrayList<>();
    Map<Integer, Reservation> reservations = new HashMap<>();
    int reservationCounter = 1001;

    public Hotel() {
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));
    }

    public void showAvailableRooms() {
        System.out.println("\n🏨 Available Rooms:");
        for (Room r : rooms) {
            if (r.isAvailable) {
                System.out.println(
                    "Room " + r.roomNumber +
                    " | " + r.category +
                    " | ₹" + r.price
                );
            }
        }
    }

    public void bookRoom(String guestName, int roomNumber) {
        for (Room r : rooms) {
            if (r.roomNumber == roomNumber && r.isAvailable) {
                r.isAvailable = false;
                Reservation res = new Reservation(reservationCounter++, guestName, r);
                reservations.put(res.reservationId, res);

                System.out.println("\n✅ Booking Confirmed!");
                System.out.println("Reservation ID: " + res.reservationId);
                System.out.println("Guest: " + guestName);
                System.out.println("Room: " + r.roomNumber + " (" + r.category + ")");
                return;
            }
        }
        System.out.println("❌ Room not available or invalid room number.");
    }

    public void cancelReservation(int reservationId) {
        Reservation res = reservations.remove(reservationId);

        if (res != null) {
            res.room.isAvailable = true;
            System.out.println("✅ Reservation cancelled successfully.");
        } else {
            System.out.println("❌ Invalid Reservation ID.");
        }
    }

    public void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No active reservations.");
            return;
        }

        System.out.println("\n📄 Current Reservations:");
        for (Reservation r : reservations.values()) {
            System.out.println(
                "ID: " + r.reservationId +
                " | Guest: " + r.guestName +
                " | Room: " + r.room.roomNumber +
                " (" + r.room.category + ")"
            );
        }
    }
}

// Main class
public class HotelReservationSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();
        int choice;

        do {
            System.out.println("\n===== Hotel Reservation System =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    hotel.showAvailableRooms();
                    break;

                case 2:
                    hotel.showAvailableRooms();
                    System.out.print("Enter guest name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter room number: ");
                    int roomNo = sc.nextInt();
                    hotel.bookRoom(name, roomNo);
                    break;

                case 3:
                    System.out.print("Enter reservation ID: ");
                    int resId = sc.nextInt();
                    hotel.cancelReservation(resId);
                    break;

                case 4:
                    hotel.viewReservations();
                    break;

                case 5:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
