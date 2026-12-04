package com.example.demo.Controller;

import com.example.demo.Model.Booking;
import com.example.demo.Service.BookingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
       
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public Booking add(@RequestBody Booking b) {
        return service.addBooking(b);
    }

    @GetMapping
    public List<Booking> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Booking getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Booking update(@PathVariable int id,
            @RequestBody Booking b) {
        return service.update(id, b);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.delete(id);
    }

    @PutMapping("/cancel/{id}")
    public Booking cancel(@PathVariable int id) {
        return service.cancel(id);
    }

    @GetMapping("/customer/{name}")
    public List<Booking> customer(@PathVariable String name) {
        return service.searchCustomer(name);
    }

    @GetMapping("/status/{status}")
    public List<Booking> status(@PathVariable String status) {
        return service.searchStatus(status);
    }

    @GetMapping("/room/{roomNumber}")
    public List<Booking> room(@PathVariable String roomNumber) {
        return service.searchRoom(roomNumber);
    }
}