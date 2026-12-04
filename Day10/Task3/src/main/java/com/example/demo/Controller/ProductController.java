
package com.example.demo.Controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.ProductEntity;
import com.example.demo.Service.ProductService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Add Product
    @PostMapping
    public ResponseEntity<ProductEntity> addProduct(
            @Valid @RequestBody ProductEntity product) {
        return new ResponseEntity<>(
                service.saveProduct(product), HttpStatus.CREATED);
    }

    // Display All Products
    @GetMapping
    public List<ProductEntity> getAllProducts() {
        return service.getAllProducts();
    }

    // Get Product By ID
    @GetMapping("/{id}")
    public ProductEntity getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    // Update Product
    @PutMapping("/{id}")
    public ProductEntity updateProduct(
            @PathVariable int id,
            @Valid @RequestBody ProductEntity product) {
        return service.updateProduct(id, product);
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

    // Search By Category
    @GetMapping("/category/{category}")
    public List<ProductEntity> getByCategory(
            @PathVariable String category) {
        return service.getByCategory(category);
    }

    // Search By Brand
    @GetMapping("/brand/{brand}")
    public List<ProductEntity> getByBrand(
            @PathVariable String brand) {
        return service.getByBrand(brand);
    }

    // Low Stock Products
    @GetMapping("/low-stock/{quantity}")
    public List<ProductEntity> getLowStock(
            @PathVariable int quantity) {
        return service.getLowStock(quantity);
    }

    // Available Products
    @GetMapping("/available")
    public List<ProductEntity> getAvailableProducts() {
        return service.getAvailableProducts();
    }
}
