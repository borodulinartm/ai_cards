package com.demo.aitool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo.aitool.entity.AiCategoryCard;
import com.demo.aitool.exception.BusinessException;
import com.demo.aitool.mapper.AiCategoryCardMapper;
import com.demo.aitool.mapper.AiToolCardMapper;
import com.demo.aitool.service.AiCategoryCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service implementation for AI Category Card
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@Service
public class AiCategoryCardServiceImpl extends ServiceImpl<AiCategoryCardMapper, AiCategoryCard> implements AiCategoryCardService {

    @Autowired
    private AiToolCardMapper toolCardMapper;

    /**
     * Finds all categories
     *
     * @return list of all categories
     */
    @Override
    public List<AiCategoryCard> findAll() {
        return list();
    }

    /**
     * Finds a category by ID
     *
     * @param categoryId the category ID
     * @return the category or null if not found
     */
    @Override
    public AiCategoryCard findById(Integer categoryId) {
        return getById(categoryId);
    }

    /**
     * Creates a new category
     *
     * @param category the category to create
     * @return the created category
     */
    @Override
    public AiCategoryCard create(AiCategoryCard category) {
        category.setCreateDate(LocalDateTime.now());
        category.setModifyDate(LocalDateTime.now());
        save(category);
        return category;
    }

    /**
     * Updates an existing category
     *
     * @param categoryId the category ID
     * @param category   the category data to update
     * @return the updated category
     */
    @Override
    public AiCategoryCard update(Integer categoryId, AiCategoryCard category) {
        AiCategoryCard existingCategory = getById(categoryId);
        if (existingCategory == null) {
            throw new BusinessException("Category not found with id: " + categoryId);
        }
        category.setCategoryId(categoryId);
        category.setCreateDate(existingCategory.getCreateDate());
        category.setModifyDate(LocalDateTime.now());
        updateById(category);
        return category;
    }

    /**
     * Deletes a category by ID
     *
     * @param categoryId the category ID
     * @return true if deleted successfully
     */
    @Override
    public boolean delete(Integer categoryId) {
        AiCategoryCard existingCategory = getById(categoryId);
        if (existingCategory == null) {
            throw new BusinessException("Category not found with id: " + categoryId);
        }
        LambdaQueryWrapper<com.demo.aitool.entity.AiToolCard> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(com.demo.aitool.entity.AiToolCard::getCategoryId, categoryId);
        long count = toolCardMapper.selectCount(queryWrapper);
        if (count > 0) {
            throw new BusinessException("Cannot delete category. It is referenced by " + count + " tool card(s)");
        }
        return removeById(categoryId);
    }

    /**
     * Checks if a category exists
     *
     * @param categoryId the category ID
     * @return true if exists
     */
    @Override
    public boolean existsById(Integer categoryId) {
        return getById(categoryId) != null;
    }
}