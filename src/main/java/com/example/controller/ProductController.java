package com.example.controller;

import com.example.dto.ProductRequest;
import com.example.dto.ProductResponse;
import com.example.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // Create (Admin)
    @PostMapping
    public ProductResponse create(@RequestBody @Valid ProductRequest request) {
        return productService.createProduct(request);
    }

    // Get All
    @GetMapping
    public List<ProductResponse> getAll() {
        return productService.getAllProducts();
    }

    // Get by ID
    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Update (Admin)
    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id,
                                 @RequestBody @Valid ProductRequest request) {
        return productService.updateProduct(id, request);
    }

    // Delete (Admin)
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
}