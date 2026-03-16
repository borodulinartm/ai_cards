package com.demo.aitool.controller;

import com.demo.aitool.entity.AiCategoryCard;
import com.demo.aitool.service.AiCategoryCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class AiCategoryCardController {

    @Autowired
    private AiCategoryCardService categoryService;

    @GetMapping
    public ResponseEntity<List<AiCategoryCard>> getAllCategories() {
        return ResponseEntity.ok(categoryService.findAll());
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<AiCategoryCard> getCategoryById(@PathVariable Integer categoryId) {
        AiCategoryCard category = categoryService.findById(categoryId);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    @PostMapping
    public ResponseEntity<AiCategoryCard> createCategory(@RequestBody AiCategoryCard category) {
        return ResponseEntity.ok(categoryService.create(category));
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<AiCategoryCard> updateCategory(@PathVariable Integer categoryId, @RequestBody AiCategoryCard category) {
        AiCategoryCard existingCategory = categoryService.findById(categoryId);
        if (existingCategory == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(categoryService.update(categoryId, category));
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Integer categoryId) {
        AiCategoryCard existingCategory = categoryService.findById(categoryId);
        if (existingCategory == null) {
            return ResponseEntity.notFound().build();
        }
        categoryService.delete(categoryId);
        return ResponseEntity.ok().build();
    }
}