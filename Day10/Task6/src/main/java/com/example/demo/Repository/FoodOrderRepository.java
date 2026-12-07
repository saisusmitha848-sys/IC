
package com.example.demo.Repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.FoodOrderEntity;

@Repository
public interface FoodOrderRepository
        extends JpaRepository<FoodOrderEntity, Integer> {

    List<FoodOrderEntity> findByCustomerNameContainingIgnoreCase(
            String customerName);

    List<FoodOrderEntity> findByOrderStatusIgnoreCase(
            String orderStatus);

    List<FoodOrderEntity> findByOrderDate(LocalDate orderDate);
}