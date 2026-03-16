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

/**
 * AI Tool Card Label relation entity (many-to-many)
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@TableName("ai_tool_card_label")
public class AiToolCardLabel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Relation primary key, auto increment
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * Card ID foreign key
     */
    private Integer cardId;

    /**
     * Label ID foreign key
     */
    private Integer labelId;

    /**
     * Creation date
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createDate;
}