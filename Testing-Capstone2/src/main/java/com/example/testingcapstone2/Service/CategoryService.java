package com.example.testingcapstone2.Service;

import com.example.testingcapstone2.ApiResponse.ApiException;
import com.example.testingcapstone2.Model.Category;
import com.example.testingcapstone2.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public void addCategory(Category category) {
        categoryRepository.save(category);
    }

    public void updateCategory(Integer id, Category category) {
        Category old = categoryRepository.findCategoryByCategoryId(id);

        if (old == null) {
            throw new ApiException("Category not found");
        }

        old.setName(category.getName());
        categoryRepository.save(old);
    }

    public void deleteCategory(Integer id) {
        Category category = categoryRepository.findCategoryByCategoryId(id);

        if (category == null) {
            throw new ApiException("Category not found");
        }

        categoryRepository.delete(category);
    }

    // Endpoints
    public List<Category> searchCategoryByName(String name) {
        List<Category> categories = categoryRepository.searchCategoryByName(name);

        if (categories.isEmpty()) {
            throw new ApiException("No categories found containing: " + name);
        }

        return categories;
    }
}
