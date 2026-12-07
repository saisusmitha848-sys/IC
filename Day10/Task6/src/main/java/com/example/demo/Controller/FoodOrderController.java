
package com.example.demo.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.demo.Model.FoodOrderEntity;
import com.example.demo.Service.FoodOrderService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/orders")
public class FoodOrderController {

    private final FoodOrderService service;

    public FoodOrderController(FoodOrderService service) {
        this.service = service;
    }

    // POST - Place new food order
    @PostMapping
    public FoodOrderEntity addOrder(
            @Valid @RequestBody FoodOrderEntity order) {

        return service.addOrder(order);
    }

    // GET - Retrieve all orders
    @GetMapping
    public List<FoodOrderEntity> getAllOrders() {
        return service.getAllOrders();
    }

    // GET - Retrieve order by ID
    @GetMapping("/{id}")
    public FoodOrderEntity getOrderById(
            @PathVariable int id) {

        return service.getOrderById(id);
    }

    // PUT - Update order
    @PutMapping("/{id}")
    public FoodOrderEntity updateOrder(
            @PathVariable int id,
            @Valid @RequestBody FoodOrderEntity order) {

        return service.updateOrder(id, order);
    }

    // DELETE - Delete order
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(
            @PathVariable int id) {

        service.deleteOrder(id);

        return ResponseEntity.ok(
                "Food order deleted successfully");
    }

    // GET - Search by customer name
    @GetMapping("/customer/{name}")
    public List<FoodOrderEntity> searchByCustomer(
            @PathVariable String name) {

        return service.searchByCustomer(name);
    }

    // GET - Search by order status
    @GetMapping("/status/{status}")
    public List<FoodOrderEntity> searchByStatus(
            @PathVariable String status) {

        return service.searchByStatus(status);
    }

    // GET - Search by order date
    @GetMapping("/date/{date}")
    public List<FoodOrderEntity> searchByDate(
            @PathVariable @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) LocalDate date) {

        return service.searchByDate(date);
    }

    // Handle invalid input
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleBadRequest(
            IllegalArgumentException e) {

        return ResponseEntity.badRequest().body(e.getMessage());
    }

    // Handle missing order
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleNotFound(
            RuntimeException e) {

        return ResponseEntity.status(404).body(e.getMessage());
    }
}
