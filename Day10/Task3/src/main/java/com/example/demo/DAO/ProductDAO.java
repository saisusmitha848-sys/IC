
package com.example.demo.DAO;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.Model.ProductEntity;
import com.example.demo.Repository.ProductRepository;

@Component
public class ProductDAO {

    private final ProductRepository repository;

    public ProductDAO(ProductRepository repository) {
        this.repository = repository;
    }

    public ProductEntity saveProduct(ProductEntity product) {
        return repository.save(product);
    }

    public List<ProductEntity> getAllProducts() {
        return repository.findAll();
    }

    public ProductEntity getProductById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"));
    }

    public ProductEntity updateProduct(int id, ProductEntity newProduct) {

        ProductEntity product = getProductById(id);

        product.setProductName(newProduct.getProductName());
        product.setCategory(newProduct.getCategory());
        product.setBrand(newProduct.getBrand());
        product.setPrice(newProduct.getPrice());
        product.setQuantity(newProduct.getQuantity());
        product.setSupplierName(newProduct.getSupplierName());

        return repository.save(product);
    }

    public void deleteProduct(int id) {
        ProductEntity product = getProductById(id);
        repository.delete(product);
    }

    public List<ProductEntity> getByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public List<ProductEntity> getByBrand(String brand) {
        return repository.findByBrandIgnoreCase(brand);
    }

    public List<ProductEntity> getLowStock(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    public List<ProductEntity> getAvailableProducts() {
        return repository.findByAvailabilityTrue();
    }
}
