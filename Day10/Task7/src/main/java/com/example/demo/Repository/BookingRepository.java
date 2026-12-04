package com.example.demo.Repository;

import com.example.demo.Model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByCustomerNameContainingIgnoreCase(String name);

    List<Booking> findByBookingStatusIgnoreCase(String status);

    List<Booking> findByRoomNumber(String roomNumber);
}