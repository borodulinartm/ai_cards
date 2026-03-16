package com.demo.aitool.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.demo.aitool.entity.AiCategoryCard;

import java.util.List;

/**
 * Service interface for AI Category Card
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
public interface AiCategoryCardService extends IService<AiCategoryCard> {

    /**
     * Finds all categories
     *
     * @return list of all categories
     */
    List<AiCategoryCard> findAll();

    /**
     * Finds a category by ID
     *
     * @param categoryId the category ID
     * @return the category or null if not found
     */
    AiCategoryCard findById(Integer categoryId);

    /**
     * Creates a new category
     *
     * @param category the category to create
     * @return the created category
     */
    AiCategoryCard create(AiCategoryCard category);

    /**
     * Updates an existing category
     *
     * @param categoryId the category ID
     * @param category   the category data to update
     * @return the updated category
     */
    AiCategoryCard update(Integer categoryId, AiCategoryCard category);

    /**
     * Deletes a category by ID
     *
     * @param categoryId the category ID
     * @return true if deleted successfully
     */
    boolean delete(Integer categoryId);

    /**
     * Checks if a category exists
     *
     * @param categoryId the category ID
     * @return true if exists
     */
    boolean existsById(Integer categoryId);
}