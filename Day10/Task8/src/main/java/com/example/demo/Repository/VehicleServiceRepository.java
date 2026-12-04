
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.VehicleServiceEntity;

public interface VehicleServiceRepository
        extends JpaRepository<VehicleServiceEntity, Integer> {

    List<VehicleServiceEntity> findByVehicleNumberIgnoreCase(
            String vehicleNumber);

    List<VehicleServiceEntity> findByServiceStatusIgnoreCase(
            String serviceStatus);

    List<VehicleServiceEntity> findByCustomerNameContainingIgnoreCase(
            String customerName);
}