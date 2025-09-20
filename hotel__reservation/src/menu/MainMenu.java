package menu;

import api.HotelResource;
import model.IRoom;
import model.Reservation;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

public class MainMenu {
    private static final HotelResource hotelResource = HotelResource.getInstance();
    private static final Scanner scanner = new Scanner(System.in);

    public static void displayMenu() {
        System.out.println("\nWelcome to Hotel Reservation System");
        System.out.println("----------------------------------");
        System.out.println("1. Find and reserve a room");
        System.out.println("2. See my reservations");
        System.out.println("3. Create an account");
        System.out.println("4. Admin");
        System.out.println("5. Exit");
        System.out.print("Please select an option: ");
    }

    public static void executeMenu() {
        int choice = 0;
        while (choice != 5) {
            displayMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        findAndReserveRoom();
                        break;
                    case 2:
                        showCustomerReservations();
                        break;
                    case 3:
                        createCustomerAccount();
                        break;
                    case 4:
                        AdminMenu.showMenu();
                        break;
                    case 5:
                        System.out.println("Thank you for using our system!");
                        break;
                    default:
                        System.out.println("Invalid option, please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number between 1-5");
            }
        }
    }

    private static void findAndReserveRoom() {
        try {
            System.out.print("Please enter the check-in date (MM/DD/YYYY): ");
            Date checkInDate = getDateInput();

            System.out.print("Please enter the check-out date (MM/DD/YYYY): ");
            Date checkOutDate = getDateInput();

            if (checkInDate.after(checkOutDate)) {
                System.out.println("Error: Check-in date must be before the check-out date.");
                return;
            }

            Collection<IRoom> availableRooms = hotelResource.findARoom(checkInDate, checkOutDate);
            if (availableRooms.isEmpty()) {
                System.out.println("Apologies, no rooms are available for the selected dates.");

                int additionalDays = 7;
                Date newCheckInDate = extendDate(checkInDate, additionalDays);
                Date newCheckOutDate = extendDate(checkOutDate, additionalDays);
                Collection<IRoom> alternativeRooms = hotelResource.findARoom(newCheckInDate, newCheckOutDate);

                if (alternativeRooms.isEmpty()) {
                    System.out.println("Unfortunately, no rooms are available for the alternative dates either.\n");
                    return;
                } else {
                    System.out.println("However, we do have rooms availability for the following alternative dates:");
                    System.out.println(format(newCheckInDate) + " - " + format(newCheckOutDate) + " Available Rooms:");
                    alternativeRooms.forEach(System.out::println);

                    System.out.print("Would you like to reserve a room for the suggested dates? (y/n): ");
                    if ("y".equalsIgnoreCase(scanner.nextLine())) {
                        proceedWithBooking(scanner, newCheckInDate, newCheckOutDate, alternativeRooms);
                    } else {
                        System.out.println("Please try selecting different dates.\n");
                    }
                    return;
                }
            }

            System.out.println("\nRooms available for your selected dates:");
            availableRooms.forEach(System.out::println);

            System.out.print("\nWould you like to proceed with a booking? (y/n): ");
            if ("y".equalsIgnoreCase(scanner.nextLine())) {
                proceedWithBooking(scanner, checkInDate, checkOutDate, availableRooms);
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please ensure you enter the date in MM/DD/YYYY format.");
        }
    }

    static Calendar calendar = Calendar.getInstance();
    static SimpleDateFormat Format = new SimpleDateFormat("MM/dd/yyyy");
    private static Date extendDate(Date alterDate, int addedDays) {
        calendar.setTime(alterDate);
        calendar.add(Calendar.DAY_OF_MONTH, addedDays);
        return calendar.getTime();
    }
    private static String format(Date date) {
        return Format.format(date);
    }

    private static void proceedWithBooking(Scanner scanner, Date checkIn, Date checkOut, Collection<IRoom> availableRooms) {
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        if (hotelResource.getCustomer(email) == null) {
            System.out.println("Customer not found. Please create an account first.");
            return;
        }

        System.out.print("Enter room number: ");
        String roomNumber = scanner.nextLine();
        IRoom room = hotelResource.getRoom(roomNumber);

        if (room == null) {
            System.out.println("Invalid room number.");
            return;
        }

        Reservation reservation = hotelResource.bookARoom(email, room, checkIn, checkOut);
        System.out.println("Reservation created successfully:");
        System.out.println(reservation);
    }

    private static void showCustomerReservations() {
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        
        Collection<Reservation> reservations = hotelResource.getCustomersReservations(email);
        if (reservations == null || reservations.isEmpty()) {
            System.out.println("No reservations found");
        } else {
            System.out.println("\nYour Reservations:");
            reservations.forEach(System.out::println);
        }
    }

    private static void createCustomerAccount() {
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        
        System.out.print("First name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Last name: ");
        String lastName = scanner.nextLine();

        try {
            hotelResource.createACustomer(email, firstName, lastName);
            System.out.println("Account created successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static Date getDateInput() throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        sdf.setLenient(false);
        return sdf.parse(scanner.nextLine());
    }

    public static void main(String[] args) {
        executeMenu();
    }
}