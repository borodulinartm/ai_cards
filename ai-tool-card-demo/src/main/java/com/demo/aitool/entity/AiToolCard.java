package com.demo.aitool.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

@TableName("ai_tool_card")
public class AiToolCard implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "card_id", type = IdType.AUTO)
    private Integer cardId;

    private String cardNameCn;

    private String cardNameZh;

    private String cardDescriptionCn;

    private String cardDescriptionZh;

    private Integer categoryId;

    private Date createTime;

    private Date updateTime;

    public Integer getCardId() {
        return cardId;
    }

    public void setCardId(Integer cardId) {
        this.cardId = cardId;
    }

    public String getCardNameCn() {
        return cardNameCn;
    }

    public void setCardNameCn(String cardNameCn) {
        this.cardNameCn = cardNameCn;
    }

    public String getCardNameZh() {
        return cardNameZh;
    }

    public void setCardNameZh(String cardNameZh) {
        this.cardNameZh = cardNameZh;
    }

    public String getCardDescriptionCn() {
        return cardDescriptionCn;
    }

    public void setCardDescriptionCn(String cardDescriptionCn) {
        this.cardDescriptionCn = cardDescriptionCn;
    }

    public String getCardDescriptionZh() {
        return cardDescriptionZh;
    }

    public void setCardDescriptionZh(String cardDescriptionZh) {
        this.cardDescriptionZh = cardDescriptionZh;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}