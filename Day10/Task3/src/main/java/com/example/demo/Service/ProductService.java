
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.ProductDAO;
import com.example.demo.Model.ProductEntity;

@Service
public class ProductService {

    private final ProductDAO dao;

    public ProductService(ProductDAO dao) {
        this.dao = dao;
    }

    public ProductEntity saveProduct(ProductEntity product) {
        return dao.saveProduct(product);
    }

    public List<ProductEntity> getAllProducts() {
        return dao.getAllProducts();
    }

    public ProductEntity getProductById(int id) {
        return dao.getProductById(id);
    }

    public ProductEntity updateProduct(int id, ProductEntity product) {
        return dao.updateProduct(id, product);
    }

    public void deleteProduct(int id) {
        dao.deleteProduct(id);
    }

    public List<ProductEntity> getByCategory(String category) {
        return dao.getByCategory(category);
    }

    public List<ProductEntity> getByBrand(String brand) {
        return dao.getByBrand(brand);
    }

    public List<ProductEntity> getLowStock(int quantity) {
        return dao.getLowStock(quantity);
    }

    public List<ProductEntity> getAvailableProducts() {
        return dao.getAvailableProducts();
    }
}
