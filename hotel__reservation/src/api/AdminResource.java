
package api;

import model.*;
import service.*;
import java.util.*;

public class AdminResource {
    private static AdminResource instance;
    
    private AdminResource() {}
    
    public static AdminResource getInstance() {
        if (instance == null) instance = new AdminResource();
        return instance;
    }

    public Customer getCustomer(String email) {
        return CustomerService.getInstance().getCustomer(email);
    }

    public void addRoom(List<IRoom> rooms) {
        rooms.forEach(room -> ReservationService.getInstance().addRoom(room));
        System.out.println("Room added successfully");
    }

    public Collection<IRoom> getAllRooms() {
        return ReservationService.getInstance().getAllRooms();
    }

    public Collection<Customer> getAllCustomers() {
        return CustomerService.getInstance().getAllCustomers();
    }

    public void displayAllReservations() {
        ReservationService.getInstance().printAllReservations();
    }
   public void printAllCustomers() {
    getAllCustomers().forEach(System.out::println);
    }

   public void printAllRooms() {
    getAllRooms().forEach(System.out::println);
   }

    public void addRooms(List<IRoom> rooms) {  
    rooms.forEach(room -> ReservationService.getInstance().addRoom(room));
    }
    public void printAllReservations() {
        Collection<Reservation> allReservations = ReservationService.getInstance().getAllReservations();
        if (allReservations.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            System.out.println("===== ALL RESERVATIONS =====");
            allReservations.forEach(System.out::println);
            System.out.println("===========================");
        }
    }
}