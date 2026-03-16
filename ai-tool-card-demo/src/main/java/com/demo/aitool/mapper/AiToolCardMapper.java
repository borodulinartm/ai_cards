package com.demo.aitool.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.demo.aitool.entity.AiToolCard;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * Mapper interface for AI Tool Card
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@Mapper
public interface AiToolCardMapper extends BaseMapper<AiToolCard> {

    /**
     * Finds all tool cards with their labels
     *
     * @return list of tool cards with labels
     */
    @Select("SELECT c.*, GROUP_CONCAT(r.label_id) as labels FROM ai_tool_card c " +
            "LEFT JOIN ai_tool_card_label r ON c.card_id = r.card_id " +
            "GROUP BY c.card_id ORDER BY c.card_id DESC")
    List<AiToolCard> findAllWithLabels();

    /**
     * Finds a tool card by ID with its labels
     *
     * @param cardId the card ID
     * @return tool card with labels
     */
    @Select("SELECT c.*, GROUP_CONCAT(r.label_id) as labels FROM ai_tool_card c " +
            "LEFT JOIN ai_tool_card_label r ON c.card_id = r.card_id " +
            "WHERE c.card_id = #{cardId} GROUP BY c.card_id")
    AiToolCard findByIdWithLabels(@Param("cardId") Integer cardId);

    /**
     * Finds tool cards by category ID with their labels
     *
     * @param categoryId the category ID
     * @return list of tool cards with labels
     */
    @Select("SELECT c.*, GROUP_CONCAT(r.label_id) as labels FROM ai_tool_card c " +
            "LEFT JOIN ai_tool_card_label r ON c.card_id = r.card_id " +
            "WHERE c.category_id = #{categoryId} GROUP BY c.card_id ORDER BY c.card_id DESC")
    List<AiToolCard> findByCategoryIdWithLabels(@Param("categoryId") Integer categoryId);
}