package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.model.Category;
import com.ecommerce.sb_ecom.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements CategoryService {

//    private List<Category> categories =  new ArrayList<>();
    @Autowired
    private CategoryRepository categoryRepository;
    private Long nextId = 1L;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category) {
        category.setId(nextId++);
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {

        Optional<Category> optionalCategory = categoryRepository.findById(categoryId);

//        Category category = categories.stream()
//                        .filter(c -> c.getId() == (categoryId))
//                        .findFirst()
//                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found"));

        if (!optionalCategory.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }
        Category category = optionalCategory.get();
       categoryRepository.delete(category);
       return "Category #" + categoryId + "deleted successfully";

    }

    @Override
    public String updateCategory(Category category, Long categoryId) {

        Category originalCategory = categoryRepository.findById(categoryId).get();

//        java.util.Optional<Category> optionalCategory = categories.stream()
//                .filter(c -> c.getId() == (categoryId))
//                .findFirst();

        if(category != null){
//            Category categoryToUpdate = optionalCategory.get();
            originalCategory.setCategoryName(category.getCategoryName());
            categoryRepository.save(originalCategory);
            return "Category #" + categoryId + "updated successfully";
        }
        else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }
    }
}
