
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.VehicleServiceDAO;
import com.example.demo.Model.VehicleServiceEntity;

@Service
public class VehicleService {

    private final VehicleServiceDAO dao;

    public VehicleService(VehicleServiceDAO dao) {
        this.dao = dao;
    }

    public VehicleServiceEntity addService(VehicleServiceEntity service) {
        return dao.saveService(service);
    }

    public List<VehicleServiceEntity> getAllServices() {
        return dao.getAllServices();
    }

    public VehicleServiceEntity getServiceById(int id) {
        return dao.getServiceById(id);
    }

    public void deleteService(int id) {
        dao.deleteService(id);
    }

    public VehicleServiceEntity updateService(
            int id, VehicleServiceEntity service) {
        return dao.updateService(id, service);
    }

    public List<VehicleServiceEntity> searchVehicle(String number) {
        return dao.searchVehicle(number);
    }

    public List<VehicleServiceEntity> searchStatus(String status) {
        return dao.searchStatus(status);
    }

    public List<VehicleServiceEntity> searchCustomer(String name) {
        return dao.searchCustomer(name);
    }

    public List<VehicleServiceEntity> getPendingServices() {
        return dao.getPendingServices();
    }
}
