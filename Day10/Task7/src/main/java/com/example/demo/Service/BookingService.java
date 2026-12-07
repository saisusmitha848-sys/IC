
package com.example.demo.Service;

import com.example.demo.DAO.BookingDAO;
import com.example.demo.Model.Booking;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingDAO dao;

    public BookingService(BookingDAO dao) {
        this.dao = dao;
    }

    // POST - Add Booking
    public Booking addBooking(Booking b) {

        validate(b);

        if (b.getBookingStatus() == null ||
                b.getBookingStatus().isBlank()) {
            b.setBookingStatus("CONFIRMED");
        }

        checkRoom(b);

        return dao.save(b);
    }

    // GET - All Bookings
    public List<Booking> getAll() {
        return dao.getAll();
    }

    // GET - Booking By ID
    public Booking getById(int id) {
        return dao.getById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found: " + id));
    }

    // PUT - Update Booking
    public Booking update(int id, Booking b) {

        Booking old = getById(id);

        validate(b);

        if (b.getBookingStatus() == null ||
                b.getBookingStatus().isBlank()) {
            b.setBookingStatus("CONFIRMED");
        }

        old.setCustomerName(b.getCustomerName());
        old.setPhoneNumber(b.getPhoneNumber());
        old.setRoomNumber(b.getRoomNumber());
        old.setRoomType(b.getRoomType());
        old.setCheckInDate(b.getCheckInDate());
        old.setCheckOutDate(b.getCheckOutDate());
        old.setNumberOfGuests(b.getNumberOfGuests());
        old.setBookingStatus(b.getBookingStatus());

        checkRoom(old);

        return dao.save(old);
    }

    // DELETE - Delete Booking
    public String delete(int id) {

        getById(id);
        dao.delete(id);

        return "Booking deleted successfully";
    }

    // Cancel Booking
    public Booking cancel(int id) {

        Booking b = getById(id);
        b.setBookingStatus("CANCELLED");

        return dao.save(b);
    }

    // Search Customer
    public List<Booking> searchCustomer(String name) {
        return dao.searchCustomer(name);
    }

    // Search Status
    public List<Booking> searchStatus(String status) {
        return dao.searchStatus(status);
    }

    // Search Room
    public List<Booking> searchRoom(String room) {
        return dao.searchRoom(room);
    }

    // Validation
    private void validate(Booking b) {

        if (b == null) {
            throw new RuntimeException("Booking data is required");
        }

        if (b.getCustomerName() == null ||
                b.getCustomerName().isBlank()) {
            throw new RuntimeException("Customer name is required");
        }

        if (b.getPhoneNumber() == null ||
                !b.getPhoneNumber().matches("[0-9]{10}")) {
            throw new RuntimeException("Enter a valid 10-digit phone number");
        }

        if (b.getRoomNumber() == null ||
                b.getRoomNumber().isBlank()) {
            throw new RuntimeException("Room number is required");
        }

        if (b.getRoomType() == null ||
                b.getRoomType().isBlank()) {
            throw new RuntimeException("Room type is required");
        }

        if (b.getCheckInDate() == null ||
                b.getCheckOutDate() == null ||
                !b.getCheckOutDate().isAfter(b.getCheckInDate())) {
            throw new RuntimeException(
                    "Check-out date must be after check-in date");
        }

        if (b.getNumberOfGuests() <= 0) {
            throw new RuntimeException("Invalid number of guests");
        }
    }

    // Room Availability Check
    private void checkRoom(Booking b) {

        if ("CANCELLED".equalsIgnoreCase(b.getBookingStatus())) {
            return;
        }

        List<Booking> bookings = dao.getAll();

        for (Booking old : bookings) {

            if (old.getId() == b.getId()) {
                continue;
            }

            if (old.getRoomNumber() != null &&
                    old.getRoomNumber().equalsIgnoreCase(b.getRoomNumber()) &&
                    !"CANCELLED".equalsIgnoreCase(old.getBookingStatus()) &&
                    b.getCheckInDate().isBefore(old.getCheckOutDate()) &&
                    b.getCheckOutDate().isAfter(old.getCheckInDate())) {

                throw new RuntimeException(
                        "Room " + b.getRoomNumber() +
                        " is already booked for these dates");
            }
        }
    }
}
