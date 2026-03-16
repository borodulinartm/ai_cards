package com.demo.aitool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo.aitool.entity.AiToolCard;
import com.demo.aitool.entity.AiToolCardLabel;
import com.demo.aitool.exception.BusinessException;
import com.demo.aitool.mapper.AiToolCardLabelMapper;
import com.demo.aitool.mapper.AiToolCardMapper;
import com.demo.aitool.service.AiCategoryCardService;
import com.demo.aitool.service.AiLabelService;
import com.demo.aitool.service.AiToolCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for AI Tool Card
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@Service
public class AiToolCardServiceImpl extends ServiceImpl<AiToolCardMapper, AiToolCard> implements AiToolCardService {

    @Autowired
    private AiToolCardMapper toolCardMapper;

    @Autowired
    private AiToolCardLabelMapper toolCardLabelMapper;

    @Autowired
    private AiCategoryCardService categoryService;

    @Autowired
    private AiLabelService labelService;

    /**
     * Finds all tool cards with labels
     *
     * @return list of all tool cards with labels
     */
    @Override
    public List<AiToolCard> findAll() {
        List<AiToolCard> cards = toolCardMapper.findAllWithLabels();
        return parseLabels(cards);
    }

    /**
     * Finds tool cards by category ID
     *
     * @param categoryId the category ID
     * @return list of tool cards with labels
     */
    @Override
    public List<AiToolCard> findByCategoryId(Integer categoryId) {
        List<AiToolCard> cards = toolCardMapper.findByCategoryIdWithLabels(categoryId);
        return parseLabels(cards);
    }

    /**
     * Finds a tool card by ID with labels
     *
     * @param cardId the card ID
     * @return the tool card with labels or null if not found
     */
    @Override
    public AiToolCard findById(Integer cardId) {
        AiToolCard card = toolCardMapper.findByIdWithLabels(cardId);
        if (card != null && card.getLabels() != null) {
            card.setLabels(parseLabelString(card.getLabels().toString()));
        }
        return card;
    }

    /**
     * Creates a new tool card
     *
     * @param card the tool card to create
     * @return the created tool card
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public AiToolCard create(AiToolCard card) {
        if (!categoryService.existsById(card.getCategoryId())) {
            throw new BusinessException("Category not found with id: " + card.getCategoryId());
        }
        labelService.validateLabelsExist(card.getLabels());
        card.setCreateDate(LocalDateTime.now());
        card.setModifyDate(LocalDateTime.now());
        save(card);
        saveCardLabels(card.getCardId(), card.getLabels());
        return findById(card.getCardId());
    }

    /**
     * Updates an existing tool card
     *
     * @param cardId the card ID
     * @param card   the tool card data to update
     * @return the updated tool card
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public AiToolCard update(Integer cardId, AiToolCard card) {
        AiToolCard existingCard = getById(cardId);
        if (existingCard == null) {
            throw new BusinessException("Tool card not found with id: " + cardId);
        }
        if (!categoryService.existsById(card.getCategoryId())) {
            throw new BusinessException("Category not found with id: " + card.getCategoryId());
        }
        labelService.validateLabelsExist(card.getLabels());
        card.setCardId(cardId);
        card.setCreateDate(existingCard.getCreateDate());
        card.setModifyDate(LocalDateTime.now());
        updateById(card);
        deleteCardLabels(cardId);
        saveCardLabels(cardId, card.getLabels());
        return findById(cardId);
    }

    /**
     * Deletes a tool card by ID
     *
     * @param cardId the card ID
     * @return true if deleted successfully
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Integer cardId) {
        AiToolCard existingCard = getById(cardId);
        if (existingCard == null) {
            throw new BusinessException("Tool card not found with id: " + cardId);
        }
        deleteCardLabels(cardId);
        return removeById(cardId);
    }

    /**
     * Checks if any tool card references the given category
     *
     * @param categoryId the category ID
     * @return true if referenced
     */
    @Override
    public boolean existsByCategoryId(Integer categoryId) {
        LambdaQueryWrapper<AiToolCard> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AiToolCard::getCategoryId, categoryId);
        return count(queryWrapper) > 0;
    }

    /**
     * Checks if any tool card references the given label
     *
     * @param labelId the label ID
     * @return true if referenced
     */
    @Override
    public boolean existsByLabelId(Integer labelId) {
        LambdaQueryWrapper<AiToolCardLabel> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AiToolCardLabel::getLabelId, labelId);
        return toolCardLabelMapper.selectCount(queryWrapper) > 0;
    }

    /**
     * Saves card-label relations
     *
     * @param cardId   the card ID
     * @param labelIds the list of label IDs
     */
    private void saveCardLabels(Integer cardId, List<Integer> labelIds) {
        if (labelIds == null || labelIds.isEmpty()) {
            return;
        }
        for (Integer labelId : labelIds) {
            AiToolCardLabel relation = AiToolCardLabel.builder()
                    .cardId(cardId)
                    .labelId(labelId)
                    .createDate(LocalDateTime.now())
                    .build();
            toolCardLabelMapper.insert(relation);
        }
    }

    /**
     * Deletes all card-label relations for a card
     *
     * @param cardId the card ID
     */
    private void deleteCardLabels(Integer cardId) {
        LambdaQueryWrapper<AiToolCardLabel> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AiToolCardLabel::getCardId, cardId);
        toolCardLabelMapper.delete(queryWrapper);
    }

    /**
     * Parses labels string to list of integers
     *
     * @param cards list of cards with labels as string
     * @return list of cards with labels as list
     */
    private List<AiToolCard> parseLabels(List<AiToolCard> cards) {
        for (AiToolCard card : cards) {
            if (card.getLabels() != null && !card.getLabels().isEmpty()) {
                Object labelsObj = card.getLabels().get(0);
                if (labelsObj instanceof String) {
                    card.setLabels(parseLabelString((String) labelsObj));
                }
            }
        }
        return cards;
    }

    /**
     * Parses comma-separated label string to list of integers
     *
     * @param labelStr the comma-separated label string
     * @return list of label IDs
     */
    private List<Integer> parseLabelString(String labelStr) {
        if (labelStr == null || labelStr.isEmpty()) {
            return new ArrayList<>();
        }
        return Arrays.stream(labelStr.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }
}