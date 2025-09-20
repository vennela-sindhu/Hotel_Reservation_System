package api;

import java.util.*;

import model.*;
import service.*;

public class HotelResource {
    private static HotelResource instance;
    
    private HotelResource() {}
    
    public static HotelResource getInstance() {
        if (instance == null) instance = new HotelResource();
        return instance;
    }

    public Customer getCustomer(String email) {
        return CustomerService.getInstance().getCustomer(email);
    }

    public void createACustomer(String email, String firstName, String lastName) {
        CustomerService.getInstance().addCustomer(email, firstName, lastName);
    }

    public IRoom getRoom(String roomNumber) {
        return ReservationService.getInstance().getARoom(roomNumber);
    }

    public Reservation bookARoom(String email, IRoom room, Date checkIn, Date checkOut) {
        return ReservationService.getInstance().reserveARoom(
            CustomerService.getInstance().getCustomer(email), 
            room, 
            checkIn, 
            checkOut
        );
    }

    public Collection<IRoom> findARoom(Date checkIn, Date checkOut) {
    return ReservationService.getInstance().findRooms(checkIn, checkOut);
}

  public Collection<Reservation> getCustomersReservations(String customerEmail) {
    return ReservationService.getInstance()
           .getCustomersReservation(CustomerService.getInstance()
           .getCustomer(customerEmail));
}
}