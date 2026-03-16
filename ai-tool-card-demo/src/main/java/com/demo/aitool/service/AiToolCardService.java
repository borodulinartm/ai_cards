package com.demo.aitool.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.demo.aitool.entity.AiToolCard;

import java.util.List;

/**
 * Service interface for AI Tool Card
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
public interface AiToolCardService extends IService<AiToolCard> {

    /**
     * Finds all tool cards with labels
     *
     * @return list of all tool cards with labels
     */
    List<AiToolCard> findAll();

    /**
     * Finds tool cards by category ID
     *
     * @param categoryId the category ID
     * @return list of tool cards with labels
     */
    List<AiToolCard> findByCategoryId(Integer categoryId);

    /**
     * Finds a tool card by ID with labels
     *
     * @param cardId the card ID
     * @return the tool card with labels or null if not found
     */
    AiToolCard findById(Integer cardId);

    /**
     * Creates a new tool card
     *
     * @param card the tool card to create
     * @return the created tool card
     */
    AiToolCard create(AiToolCard card);

    /**
     * Updates an existing tool card
     *
     * @param cardId the card ID
     * @param card   the tool card data to update
     * @return the updated tool card
     */
    AiToolCard update(Integer cardId, AiToolCard card);

    /**
     * Deletes a tool card by ID
     *
     * @param cardId the card ID
     * @return true if deleted successfully
     */
    boolean delete(Integer cardId);

    /**
     * Checks if any tool card references the given category
     *
     * @param categoryId the category ID
     * @return true if referenced
     */
    boolean existsByCategoryId(Integer categoryId);

    /**
     * Checks if any tool card references the given label
     *
     * @param labelId the label ID
     * @return true if referenced
     */
    boolean existsByLabelId(Integer labelId);
}