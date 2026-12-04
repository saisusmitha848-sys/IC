package com.example.demo.DAO;

import com.example.demo.Model.Booking;
import com.example.demo.Repository.BookingRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class BookingDAO {

    private final BookingRepository repo;

    public BookingDAO(BookingRepository repo) {
        this.repo = repo;
    }

    public Booking save(Booking b) {
        return repo.save(b);
    }

    public List<Booking> getAll() {
        return repo.findAll();
    }

    public Optional<Booking> getById(int id) {
        return repo.findById(id);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    public List<Booking> searchCustomer(String name) {
        return repo.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<Booking> searchStatus(String status) {
        return repo.findByBookingStatusIgnoreCase(status);
    }

    public List<Booking> searchRoom(String room) {
        return repo.findByRoomNumber(room);
    }
}