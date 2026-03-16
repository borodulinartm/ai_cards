package com.demo.aitool.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * AI Tool Card entity
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("ai_tool_card")
public class AiToolCard implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Card primary key, auto increment
     */
    @TableId(value = "card_id", type = IdType.AUTO)
    private Integer cardId;

    /**
     * Card name in Chinese
     */
    private String cardNameCn;

    /**
     * Card name in English
     */
    private String cardNameZh;

    /**
     * Card description in Chinese
     */
    private String cardDescriptionCn;

    /**
     * Card description in English
     */
    private String cardDescriptionZh;

    /**
     * Link to the tool
     */
    private String link;

    /**
     * Category ID foreign key
     */
    private Integer categoryId;

    /**
     * Image link
     */
    private String imageLink;

    /**
     * List of label IDs (mapped via JOIN)
     */
    private List<Integer> labels;

    /**
     * Creation date
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createDate;

    /**
     * Modification date
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime modifyDate;
}