package com.example.userdemo.service;

import com.example.userdemo.dto.CategoryRequest;
import com.example.userdemo.dto.CategoryResponse;
import com.example.userdemo.entity.CategoryEntity;
import com.example.userdemo.exception.CategoryException;
import com.example.userdemo.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository=categoryRepository;
    }
@Transactional
    public CategoryResponse createNewCategory(CategoryRequest request) throws CategoryException {
        if (request.getName()!=null && request.getName().trim().isEmpty()){
            throw new CategoryException("Category Name can not be empty");
        }
        if (categoryRepository.existsByNameIgnoreCase(request.getName())){
            throw new CategoryException("Name already exists");
        }
    CategoryEntity category = new CategoryEntity();
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setActive(true);
        category.setCreatedAt(LocalDateTime.now());
        category.setUpdatedAt(LocalDateTime.now());

        CategoryEntity savedcategory = categoryRepository.save(category);

        return null;

    }


}
