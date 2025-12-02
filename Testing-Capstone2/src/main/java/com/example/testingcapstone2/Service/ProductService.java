package com.example.testingcapstone2.Service;

import com.example.testingcapstone2.ApiResponse.ApiException;
import com.example.testingcapstone2.Model.Product;
import com.example.testingcapstone2.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void addProduct(Product product) {

        if (productRepository.checkCategoryExists(product.getCategoryId()) == 0) {
            throw new ApiException("Category does not exist") ;
        }

        if (productRepository.checkCompanyExists(product.getCompanyId()) == 0) {
            throw new ApiException("Company does not exist") ;
        }

        product.setStatus("open");
        productRepository.save(product);

    }

    public void updateProduct(Integer id, Product product) {
        Product old = productRepository.findProductByProductId(id);
        if (old == null){
            throw new ApiException("Product not found");
        }

        if (productRepository.checkCategoryExists(product.getCategoryId()) == 0) {
            throw new ApiException("Category does not exist") ;
        }

        if (productRepository.checkCompanyExists(product.getCompanyId()) == 0) {
            throw new ApiException("Company does not exist") ;
        }

        old.setName(product.getName());
        old.setType(product.getType());
        old.setDescription(product.getDescription());
        old.setCategoryId(product.getCategoryId());
        old.setCompanyId(product.getCompanyId());
        product.setStatus(old.getStatus());

        productRepository.save(old);
    }

    public void deleteProduct(Integer id) {
        Product product = productRepository.findProductByProductId(id);
        if (product == null){
            throw new ApiException("Product not found");
        }

        productRepository.delete(product);
    }

    //Endpoints
    public void startTesting(Integer productId) {
        Product product = productRepository.findProductByProductId(productId);

        if (product == null){
            throw new ApiException("Product not found");
        }

        if (!product.getStatus().equals("open")) {
            throw new ApiException("Product must be open to start testing");
        }

        product.setStatus("in-testing");
        productRepository.save(product);
    }

    public void closeProduct(Integer productId) {
        Product product = productRepository.findProductByProductId(productId);

        if (product == null){
            throw new ApiException("Product not found");
        }

        if (!product.getStatus().equalsIgnoreCase("open")){
            throw new ApiException("Product is already closed");
        }

        product.setStatus("closed");
        productRepository.save(product);
    }

    public void completeProduct(Integer productId) {
        Product product = productRepository.findProductByProductId(productId);

        if (product == null){
            throw new ApiException("Product not found");
        }
        if (!product.getStatus().equals("in-testing")) {
            throw new ApiException("Product must be in-testing to be completed");
        }

        product.setStatus("completed");
        productRepository.save(product);
    }

    public void reopenProduct(Integer productId) {
        Product product = productRepository.findProductByProductId(productId);

        if (product == null){
            throw new ApiException("Product not found");
        }

        if (!product.getStatus().equalsIgnoreCase("completed")) {
            throw new ApiException("Only completed products can be reopened");
        }

        product.setStatus("open");
        productRepository.save(product);
    }



    public List<Product> getProductsByStatus(String status) {
        List<Product> products = productRepository.findProductsByStatus(status);

        if (products.isEmpty()) {
            throw new ApiException("No products with status: " + status);
        }

        return products;
    }

    public List<Product> getProductsByCategory(String name) {
        List<Product> products = productRepository.findProductsByCategoryName(name);

        if (products.isEmpty()) {
            throw new ApiException("No products found for this category: " + name);
        }

        return products;
    }

    public List<Product> searchProductsByName(String name) {
        List<Product> products = productRepository.searchProductsByName(name);

        if (products.isEmpty()) {
            throw new ApiException("No products found with name: " + name);
        }

        return products;
    }

    public List<Product> getProductsByCompany(String name) {
        List<Product> products = productRepository.findProductsByCompanyName(name);

        if (products.isEmpty()) {
            throw new ApiException("No products found for company: " + name);
        }

        return products;
    }





}
