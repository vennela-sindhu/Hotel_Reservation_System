package menu;
import api.AdminResource;
import java.util.*;
import model.*;
import service.ReservationService;

public class AdminMenu {
    public static void showMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n========= Admin Menu =========");
            System.out.println("1. View All Customers");
            System.out.println("2. View All Rooms");
            System.out.println("3. View All Reservations");
            System.out.println("4. Add New Rooms");
            System.out.println("5. Return to Main Menu");
            System.out.print("Choose an option: ");

            try {
                int option = Integer.parseInt(scanner.nextLine()); 
                switch (option) {
                    case 1 -> AdminResource.getInstance().printAllCustomers();
                    case 2 -> AdminResource.getInstance().printAllRooms();
                    case 3 -> AdminResource.getInstance().printAllReservations();
                    case 4 -> addRoom(scanner);
                    case 5 -> {
                        System.out.println("Returning to Main Menu...");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Please select a valid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    private static void addRoom(Scanner scanner) {
        System.out.println("\n=== Enter Room Details ===");
        String roomNumber;
        while(true){
            System.out.print("Enter room number: ");
            roomNumber = scanner.nextLine();

            if (ReservationService.getInstance().isRoomExists(roomNumber)) {
                System.out.println("Error: Room " + roomNumber + " already exists.");
            } else {
                break;
            }
        }

        System.out.print("Enter room type (SINGLE/DOUBLE): ");
        String typeInput = scanner.nextLine().trim().toUpperCase();
        RoomType roomType = typeInput.equals("SINGLE") ? RoomType.SINGLE : RoomType.DOUBLE;

        System.out.print("Enter room price: ");
        double price;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price. Setting price to default (0).");
            price = 0.0;
        }

        IRoom room = new Room(roomNumber, price, roomType);
        AdminResource.getInstance().addRooms(Collections.singletonList(room)); 

        System.out.println("Room successfully added: " + room);
    }
}
