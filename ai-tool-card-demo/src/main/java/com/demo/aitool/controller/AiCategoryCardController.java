package com.demo.aitool.controller;

import com.demo.aitool.entity.AiCategoryCard;
import com.demo.aitool.service.AiCategoryCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for AI Category Card operations
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@RestController
@RequestMapping("/api/categories")
public class AiCategoryCardController {

    @Autowired
    private AiCategoryCardService categoryService;

    /**
     * Retrieves all categories
     *
     * @return list of all categories
     */
    @GetMapping
    public ResponseEntity<List<AiCategoryCard>> getAllCategories() {
        return ResponseEntity.ok(categoryService.findAll());
    }

    /**
     * Retrieves a category by ID
     *
     * @param categoryId the category ID
     * @return the category if found, 404 otherwise
     */
    @GetMapping("/{categoryId}")
    public ResponseEntity<AiCategoryCard> getCategoryById(@PathVariable Integer categoryId) {
        AiCategoryCard category = categoryService.findById(categoryId);
        if (category == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(category);
    }

    /**
     * Creates a new category
     *
     * @param category the category to create
     * @return the created category
     */
    @PostMapping
    public ResponseEntity<AiCategoryCard> createCategory(@RequestBody AiCategoryCard category) {
        return ResponseEntity.ok(categoryService.create(category));
    }

    /**
     * Updates an existing category
     *
     * @param categoryId the category ID
     * @param category   the category data to update
     * @return the updated category
     */
    @PutMapping("/{categoryId}")
    public ResponseEntity<AiCategoryCard> updateCategory(@PathVariable Integer categoryId, @RequestBody AiCategoryCard category) {
        AiCategoryCard existingCategory = categoryService.findById(categoryId);
        if (existingCategory == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(categoryService.update(categoryId, category));
    }

    /**
     * Deletes a category by ID
     *
     * @param categoryId the category ID
     * @return 200 if deleted, 404 if not found
     */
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