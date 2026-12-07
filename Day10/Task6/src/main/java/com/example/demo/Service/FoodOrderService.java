
package com.example.demo.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.FoodOrderDAO;
import com.example.demo.Model.FoodOrderEntity;

@Service
public class FoodOrderService {

    private final FoodOrderDAO dao;

    public FoodOrderService(FoodOrderDAO dao) {
        this.dao = dao;
    }

    // Validate order details
    private void validateOrder(FoodOrderEntity order) {

        if (order.getQuantity() == null ||
                order.getQuantity() <= 0) {

            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }

        if (order.getPrice() == null ||
                order.getPrice() <= 0) {

            throw new IllegalArgumentException(
                    "Price must be greater than zero");
        }

        if (order.getOrderStatus() != null &&
                !List.of("PENDING", "PREPARING",
                        "DELIVERED", "CANCELLED")
                        .contains(order.getOrderStatus())) {

            throw new IllegalArgumentException(
                    "Invalid order status");
        }

        // Calculate total amount automatically
        order.setTotalAmount(
                order.getQuantity() * order.getPrice());
    }

    // POST
    public FoodOrderEntity addOrder(FoodOrderEntity order) {
        validateOrder(order);
        return dao.saveOrder(order);
    }

    // GET all
    public List<FoodOrderEntity> getAllOrders() {
        return dao.getAllOrders();
    }

    // GET by ID
    public FoodOrderEntity getOrderById(int id) {
        return dao.getOrderById(id);
    }

    // PUT
    public FoodOrderEntity updateOrder(
            int id, FoodOrderEntity order) {

        validateOrder(order);
        return dao.updateOrder(id, order);
    }

    // DELETE
    public void deleteOrder(int id) {
        dao.deleteOrder(id);
    }

    // Search by customer
    public List<FoodOrderEntity> searchByCustomer(String name) {
        return dao.searchByCustomer(name);
    }

    // Search by status
    public List<FoodOrderEntity> searchByStatus(String status) {
        return dao.searchByStatus(status.toUpperCase());
    }

    // Search by date
    public List<FoodOrderEntity> searchByDate(LocalDate date) {
        return dao.searchByDate(date);
    }
}