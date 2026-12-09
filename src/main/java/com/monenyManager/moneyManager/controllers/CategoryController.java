package com.monenyManager.moneyManager.controllers;

import com.monenyManager.moneyManager.dtos.CategoryDto;
import com.monenyManager.moneyManager.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/category")
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping("/save-category")
    public ResponseEntity<CategoryDto> SaveCategory(@RequestBody CategoryDto categoryDto){
       CategoryDto savedCategory =  categoryService.SaveCategory(categoryDto);
       return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
    }

    @GetMapping("getcurrent-usercategories")
    public ResponseEntity<List<CategoryDto>> getCurrentUserCategories(){
        List<CategoryDto> categories = categoryService.getCurrentUserCategory();
        return  ResponseEntity.ok(categories);
    }

    @GetMapping("getcategory-bytype/{type}")
    public ResponseEntity<List<CategoryDto>> getCategoryByType(@PathVariable String type){
        List<CategoryDto> categories = categoryService.getCategoryByTypeandProfileId(type);
        return ResponseEntity.ok(categories);
    }
    //findByIdAndUpdate
    @PutMapping("update-category/{id}")
     public ResponseEntity<CategoryDto> UpdateCategoryByid(@PathVariable Long id ,@RequestBody CategoryDto categoryDto){
     CategoryDto category = categoryService.findByIdAndUpdate(id,categoryDto);
    return  ResponseEntity.ok(category);
    }

}
