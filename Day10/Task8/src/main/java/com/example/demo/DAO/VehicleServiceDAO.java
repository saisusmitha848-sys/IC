
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.VehicleServiceEntity;
import com.example.demo.Repository.VehicleServiceRepository;

@Component
public class VehicleServiceDAO {

    private final VehicleServiceRepository repository;

    public VehicleServiceDAO(VehicleServiceRepository repository) {
        this.repository = repository;
    }

    public VehicleServiceEntity saveService(VehicleServiceEntity service) {
        return repository.save(service);
    }

    public List<VehicleServiceEntity> getAllServices() {
        return repository.findAll();
    }

    public VehicleServiceEntity getServiceById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service not found"));
    }

    public void deleteService(int id) {
        VehicleServiceEntity service = getServiceById(id);
        repository.delete(service);
    }

    public VehicleServiceEntity updateService(
            int id, VehicleServiceEntity service) {

        VehicleServiceEntity old = getServiceById(id);

        old.setCustomerName(service.getCustomerName());
        old.setPhoneNumber(service.getPhoneNumber());
        old.setVehicleNumber(service.getVehicleNumber());
        old.setVehicleModel(service.getVehicleModel());
        old.setServiceType(service.getServiceType());
        old.setServiceCharge(service.getServiceCharge());
        old.setServiceDate(service.getServiceDate());
        old.setServiceStatus(service.getServiceStatus());

        return repository.save(old);
    }

    public List<VehicleServiceEntity> searchVehicle(String number) {
        return repository.findByVehicleNumberIgnoreCase(number);
    }

    public List<VehicleServiceEntity> searchStatus(String status) {
        return repository.findByServiceStatusIgnoreCase(status);
    }

    public List<VehicleServiceEntity> searchCustomer(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }

    public List<VehicleServiceEntity> getPendingServices() {
        return repository.findByServiceStatusIgnoreCase("PENDING");
    }
}
