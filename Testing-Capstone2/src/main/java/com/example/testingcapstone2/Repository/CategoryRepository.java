package com.example.testingcapstone2.Repository;

import com.example.testingcapstone2.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface CategoryRepository extends JpaRepository<Category,Integer> {
    Category findCategoryByCategoryId(Integer id);


    //for endpoints
    @Query("select c from Category c where lower(c.name) like lower(concat('%', :name, '%'))")
    List<Category> searchCategoryByName(String name);

    @Query("select c.categoryId from Category c where lower(c.name) = lower(:name)")
    Integer findCategoryIdByName(String name);


}
