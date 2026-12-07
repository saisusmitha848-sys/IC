
package com.example.demo.DAO;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.FoodOrderEntity;
import com.example.demo.Repository.FoodOrderRepository;

@Component
public class FoodOrderDAO {

    private final FoodOrderRepository repository;

    public FoodOrderDAO(FoodOrderRepository repository) {
        this.repository = repository;
    }

    // Insert order
    public FoodOrderEntity saveOrder(FoodOrderEntity order) {
        return repository.save(order);
    }

    // Retrieve all orders
    public List<FoodOrderEntity> getAllOrders() {
        return repository.findAll();
    }

    // Retrieve order by ID
    public FoodOrderEntity getOrderById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + id));
    }

    // Update order
    public FoodOrderEntity updateOrder(
            int id, FoodOrderEntity order) {

        FoodOrderEntity old = getOrderById(id);

        old.setCustomerName(order.getCustomerName());
        old.setPhoneNumber(order.getPhoneNumber());
        old.setFoodName(order.getFoodName());
        old.setQuantity(order.getQuantity());
        old.setPrice(order.getPrice());
        old.setOrderStatus(order.getOrderStatus());
        old.setOrderDate(order.getOrderDate());

        return repository.save(old);
    }

    // Delete order
    public void deleteOrder(int id) {
        FoodOrderEntity order = getOrderById(id);
        repository.delete(order);
    }

    // Search by customer
    public List<FoodOrderEntity> searchByCustomer(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    // Search by status
    public List<FoodOrderEntity> searchByStatus(String status) {
        return repository.findByOrderStatusIgnoreCase(status);
    }

    // Search by date
    public List<FoodOrderEntity> searchByDate(LocalDate date) {
        return repository.findByOrderDate(date);
    }
}
