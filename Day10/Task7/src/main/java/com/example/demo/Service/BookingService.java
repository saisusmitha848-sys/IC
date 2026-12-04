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

    public Booking addBooking(Booking b) {

        validate(b);
        checkRoom(b);

        if (b.getBookingStatus() == null ||
                b.getBookingStatus().isBlank()) {
            b.setBookingStatus("CONFIRMED");
        }

        return dao.save(b);
    }

    public List<Booking> getAll() {
        return dao.getAll();
    }

    public Booking getById(int id) {
        return dao.getById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public Booking update(int id, Booking b) {

        Booking old = getById(id);

        b.setCustomerName(b.getCustomerName());
        checkRoom(b);

        old.setCustomerName(b.getCustomerName());
        old.setPhoneNumber(b.getPhoneNumber());
        old.setRoomNumber(b.getRoomNumber());
        old.setRoomType(b.getRoomType());
        old.setCheckInDate(b.getCheckInDate());
        old.setCheckOutDate(b.getCheckOutDate());
        old.setNumberOfGuests(b.getNumberOfGuests());
        old.setBookingStatus(b.getBookingStatus());

        validate(old);
        checkRoom(old);

        return dao.save(old);
    }

    public String delete(int id) {
        getById(id);
        dao.delete(id);
        return "Booking deleted successfully";
    }

    public Booking cancel(int id) {
        Booking b = getById(id);
        b.setBookingStatus("CANCELLED");
        return dao.save(b);
    }

    public List<Booking> searchCustomer(String name) {
        return dao.searchCustomer(name);
    }

    public List<Booking> searchStatus(String status) {
        return dao.searchStatus(status);
    }

    public List<Booking> searchRoom(String room) {
        return dao.searchRoom(room);
    }

    private void validate(Booking b) {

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

    private void checkRoom(Booking b) {

        if ("CANCELLED".equalsIgnoreCase(b.getBookingStatus())) {
            return;
        }

        List<Booking> bookings = dao.getAll();

        for (Booking old : bookings) {

            if (old.getId() == b.getId()) {
                continue;
            }

            if (old.getRoomNumber().equals(b.getRoomNumber()) &&
                    !"CANCELLED".equalsIgnoreCase(old.getBookingStatus()) &&
                    b.getCheckInDate().isBefore(old.getCheckOutDate()) &&
                    b.getCheckOutDate().isAfter(old.getCheckInDate())) {

                throw new RuntimeException("Room already booked for these dates");
            }
        }
    }
}