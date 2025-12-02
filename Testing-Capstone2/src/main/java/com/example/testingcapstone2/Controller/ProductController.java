package com.example.testingcapstone2.Controller;

import com.example.testingcapstone2.ApiResponse.ApiResponse;
import com.example.testingcapstone2.Model.Product;
import com.example.testingcapstone2.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;


    @GetMapping("/get")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(productService.getAllProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody Product product) {
        productService.addProduct(product);

        return ResponseEntity.status(200).body(new ApiResponse("Product added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @Valid @RequestBody Product product) {
         productService.updateProduct(id, product);

        return ResponseEntity.status(200).body(new ApiResponse("Product updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
        productService.deleteProduct(id);

        return ResponseEntity.status(200).body(new ApiResponse("Product deleted"));
    }

    //Endpoints
    @PutMapping("/start-testing/{id}")
    public ResponseEntity<?> startTesting(@PathVariable Integer id) {
        productService.startTesting(id);
        return ResponseEntity.status(200).body(new ApiResponse("Product moved to in-testing"));
    }

    @PutMapping("/close/{id}")
    public ResponseEntity<?> close(@PathVariable Integer id) {
        productService.closeProduct(id);
        return ResponseEntity.status(200).body(new ApiResponse("Product closed"));
    }

    @PutMapping("/complete/{id}")
    public ResponseEntity<?> complete(@PathVariable Integer id) {
        productService.completeProduct(id);
        return ResponseEntity.status(200).body(new ApiResponse("Product completed"));
    }

    @PutMapping("/reopen/{id}")
    public ResponseEntity<?> reopen(@PathVariable Integer id) {
        productService.reopenProduct(id);
        return ResponseEntity.status(200).body(new ApiResponse("Product reopened"));
    }


    @GetMapping("/by-status/{status}")
    public ResponseEntity<?> getProductsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(productService.getProductsByStatus(status));
    }

    @GetMapping("/category/{name}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable String name) {
        return ResponseEntity.ok(productService.getProductsByCategory(name));
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<?> searchProducts(@PathVariable String name) {
        return ResponseEntity.ok(productService.searchProductsByName(name));
    }

    @GetMapping("/company/{name}")
    public ResponseEntity<?> getProductsByCompany(@PathVariable String name) {
        return ResponseEntity.ok(productService.getProductsByCompany(name));
    }









}
