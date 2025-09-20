package service;

import model.*;
import java.util.*;

public class ReservationService {
    private static ReservationService instance;
    private final Map<String, IRoom> rooms = new HashMap<>();
    private final List<Reservation> reservations = new ArrayList<>();

    private ReservationService() {}
    
    public static ReservationService getInstance() {
        if (instance == null) instance = new ReservationService();
        return instance;
    }

    public void addRoom(IRoom room) {
        rooms.put(room.getRoomNumber(), room);
    }

    public IRoom getARoom(String roomId) {
        return rooms.get(roomId);
    }

    public Reservation reserveARoom(Customer customer, IRoom room, Date checkIn, Date checkOut) {
        Reservation reservation = new Reservation(customer, room, checkIn, checkOut);
        reservations.add(reservation);
        return reservation;
    }

    public void printAllReservations() {
        reservations.forEach(System.out::println);
    }

    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }
    
    public boolean isRoomExists(String roomId) {
        return rooms.containsKey(roomId);
    }
    
public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
    Collection<IRoom> availableRooms = new ArrayList<>();
    for (IRoom room : rooms.values()) {
        boolean isAvailable = true;
        for (Reservation reservation : reservations) {
            if (reservation.getRoom().equals(room) && 
                datesOverlap(checkInDate, checkOutDate, 
                           reservation.getCheckInDate(), 
                           reservation.getCheckOutDate())) {
                isAvailable = false;
                break;
            }
        }
        if (isAvailable) {
            availableRooms.add(room);
        }
    }
    return availableRooms;
}
   private boolean datesOverlap(Date start1, Date end1, Date start2, Date end2) {
    return start1.before(end2) && end1.after(start2);
}
public Collection<Reservation> getCustomersReservation(Customer customer) {
    List<Reservation> customerReservations = new ArrayList<>();
    for (Reservation reservation : reservations) {
        if (reservation.getCustomer().equals(customer)) {
            customerReservations.add(reservation);
        }
    }
    return customerReservations;
}
public Collection<Reservation> getAllReservations() {
    return new ArrayList<>(reservations); // Return copy of reservations list
}
}
