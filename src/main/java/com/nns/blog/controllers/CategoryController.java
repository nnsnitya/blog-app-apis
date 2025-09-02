package com.nns.blog.controllers;

import com.nns.blog.constants.ApiConstants;
import com.nns.blog.constants.Code;
import com.nns.blog.payloads.CategoryDto;
import com.nns.blog.services.CategoryService;
import com.nns.blog.utils.RespHandler;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(ApiConstants.VERSION1+"/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    //create
    @PostMapping("/")
    public ResponseEntity<?> createCategory(@Valid @RequestBody CategoryDto categoryDto) {
        CategoryDto createdCat = categoryService.createCategory(categoryDto);
        return RespHandler.genResp("Category created", HttpStatus.CREATED, createdCat, Code.SUCCESS.getCode());
    }

    //update
    @PutMapping("/{catId}")
    public ResponseEntity<?> updateCategory(@Valid @RequestBody CategoryDto catDto, @PathVariable Long catId) {
        CategoryDto updatedCatDto = categoryService.updateCategory(catDto, catId);
        return RespHandler.genResp("Cat Updated", HttpStatus.OK, updatedCatDto, Code.SUCCESS.getCode());

    }

    //delete
    @DeleteMapping("/{catId}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long catId) {
        categoryService.deleteCategory(catId);
        return RespHandler.genResp("Cat Deleted", HttpStatus.OK, null, Code.SUCCESS.getCode());

    }

    //get
    @GetMapping("/{catId}")
    public ResponseEntity<?> getCategory(@PathVariable Long catId) {
        return RespHandler.genResp("", HttpStatus.OK, categoryService.getCategory(catId), Code.SUCCESS.getCode());

    }

    //getAll
    @GetMapping("/")
    public ResponseEntity<?> getCategories() {
        return RespHandler.genResp("All Category List", HttpStatus.OK, categoryService.getCategories(), Code.SUCCESS.getCode());

    }
}
