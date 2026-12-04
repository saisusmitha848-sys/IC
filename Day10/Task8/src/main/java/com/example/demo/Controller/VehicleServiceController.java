
package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.demo.Model.VehicleServiceEntity;
import com.example.demo.Service.VehicleService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/vehicle-services")
public class VehicleServiceController {

    private final VehicleService service;

    public VehicleServiceController(VehicleService service) {
        this.service = service;
    }

    // Insert service
    @PostMapping
    public VehicleServiceEntity addService(
            @Valid @RequestBody VehicleServiceEntity vehicle) {
        return service.addService(vehicle);
    }

    // Get all services
    @GetMapping
    public List<VehicleServiceEntity> getAllServices() {
        return service.getAllServices();
    }

    // Get service by ID
    @GetMapping("/{id}")
    public VehicleServiceEntity getServiceById(@PathVariable int id) {
        return service.getServiceById(id);
    }

    // Update service
    @PutMapping("/{id}")
    public VehicleServiceEntity updateService(
            @PathVariable int id,
            @Valid @RequestBody VehicleServiceEntity vehicle) {
        return service.updateService(id, vehicle);
    }

    // Delete service
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteService(@PathVariable int id) {
        service.deleteService(id);
        return ResponseEntity.ok("Service deleted successfully");
    }

    // Search by vehicle number
    @GetMapping("/vehicle/{number}")
    public List<VehicleServiceEntity> searchVehicle(
            @PathVariable String number) {
        return service.searchVehicle(number);
    }

    // Search by status
    @GetMapping("/status/{status}")
    public List<VehicleServiceEntity> searchStatus(
            @PathVariable String status) {
        return service.searchStatus(status.toUpperCase());
    }

    // Search by customer
    @GetMapping("/customer/{name}")
    public List<VehicleServiceEntity> searchCustomer(
            @PathVariable String name) {
        return service.searchCustomer(name);
    }

    // Get all pending services
    @GetMapping("/pending")
    public List<VehicleServiceEntity> getPendingServices() {
        return service.getPendingServices();
    }

    // Handle missing records
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleError(RuntimeException e) {
        return ResponseEntity.status(404).body(e.getMessage());
    }
}
