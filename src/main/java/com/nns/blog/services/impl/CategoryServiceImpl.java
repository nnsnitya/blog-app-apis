package com.nns.blog.services.impl;

import com.nns.blog.entities.Category;
import com.nns.blog.exceptions.ResourceNotFoundException;
import com.nns.blog.payloads.CategoryDto;
import com.nns.blog.repositories.CategoryRepository;
import com.nns.blog.services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category = this.modelMapper.map(categoryDto, Category.class);
        Category addedCat = categoryRepo.save(category);
        return this.modelMapper.map(addedCat, CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, Long categoryId) {
        Category cat = categoryRepo.findById(categoryId)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Category", "Id", categoryId));
        cat.setCategoryTitle(categoryDto.getCategoryTitle());
        cat.setCategoryDesc(categoryDto.getCategoryDesc());
        Category updatedCat = categoryRepo.save(cat);
        return modelMapper.map(updatedCat, CategoryDto.class);
    }

    @Override
    public void deleteCategory(Long categoryId) {
        Category category = this.categoryRepo.findById(categoryId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Category", "Id", categoryId));
        this.categoryRepo.delete(category);
    }

    @Override
    public CategoryDto getCategory(Long categoryId) {
        Category cat = categoryRepo.findById(categoryId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Category", "Id", categoryId));

        return modelMapper.map(cat, CategoryDto.class);
    }

    @Override
    public List<CategoryDto> getCategories() {
        List<Category> categories = categoryRepo.findAll();
        List<CategoryDto> catDtos = categories.stream().map((c) -> modelMapper.map(c, CategoryDto.class)).collect(Collectors.toList());
        return catDtos;
    }
}
