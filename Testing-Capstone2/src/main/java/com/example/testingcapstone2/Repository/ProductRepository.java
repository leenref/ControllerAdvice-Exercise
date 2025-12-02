package com.example.testingcapstone2.Repository;

import com.example.testingcapstone2.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Integer> {
    Product findProductByProductId(Integer productId);

    @Query("select count(c) from Category c where c.categoryId = :categoryId")
    Integer checkCategoryExists(Integer categoryId);

    @Query("select count(comp) from Company comp where comp.companyId = :companyId")
    Integer checkCompanyExists(Integer companyId);

    //for endpoints
    @Query("select p.status from Product p where p.productId = :productId")
    String getProductStatus(@Param("productId") Integer productId);

    @Query("select p from Product p where lower(p.status) = lower(:status)")
    List<Product> findProductsByStatus(String status);


    @Query("select p from Product p where p.categoryId = (select c.categoryId from Category c where lower(c.name) = lower(:name))")
    List<Product> findProductsByCategoryName(String name);


    @Query("select p from Product p where lower(p.name) like lower(concat('%', :name, '%'))")
    List<Product> searchProductsByName(String name);

    @Query("select p from Product p where p.companyId = (select comp.companyId from Company comp where lower(comp.name) = lower(:name))")
    List<Product> findProductsByCompanyName(String name);







}
