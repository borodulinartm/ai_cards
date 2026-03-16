package com.demo.aitool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo.aitool.entity.AiToolCard;
import com.demo.aitool.mapper.AiToolCardMapper;
import com.demo.aitool.service.AiToolCardService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AiToolCardServiceImpl extends ServiceImpl<AiToolCardMapper, AiToolCard> implements AiToolCardService {

    @Override
    public List<AiToolCard> findAll() {
        return list();
    }

    @Override
    public List<AiToolCard> findByCategoryId(Integer categoryId) {
        LambdaQueryWrapper<AiToolCard> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AiToolCard::getCategoryId, categoryId);
        return list(queryWrapper);
    }

    @Override
    public AiToolCard findById(Integer cardId) {
        return getById(cardId);
    }

    @Override
    public AiToolCard create(AiToolCard card) {
        save(card);
        return card;
    }

    @Override
    public AiToolCard update(Integer cardId, AiToolCard card) {
        card.setCardId(cardId);
        updateById(card);
        return card;
    }

    @Override
    public boolean delete(Integer cardId) {
        return removeById(cardId);
    }
}