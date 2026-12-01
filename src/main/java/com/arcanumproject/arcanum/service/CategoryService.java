package com.arcanumproject.arcanum.service;

import com.arcanumproject.arcanum.model.Category;
import com.arcanumproject.arcanum.payload.CategoryDTO;
import com.arcanumproject.arcanum.payload.CategoryResponse;

public interface CategoryService {
    CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
    CategoryDTO createCategory(CategoryDTO categoryDTO);

    CategoryDTO deleteCategory(Long categoryId);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}
