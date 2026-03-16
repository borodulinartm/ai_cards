package com.demo.aitool.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo.aitool.entity.AiCategoryCard;
import com.demo.aitool.mapper.AiCategoryCardMapper;
import com.demo.aitool.service.AiCategoryCardService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AiCategoryCardServiceImpl extends ServiceImpl<AiCategoryCardMapper, AiCategoryCard> implements AiCategoryCardService {

    @Override
    public List<AiCategoryCard> findAll() {
        return list();
    }

    @Override
    public AiCategoryCard findById(Integer categoryId) {
        return getById(categoryId);
    }

    @Override
    public AiCategoryCard create(AiCategoryCard category) {
        save(category);
        return category;
    }

    @Override
    public AiCategoryCard update(Integer categoryId, AiCategoryCard category) {
        category.setCategoryId(categoryId);
        updateById(category);
        return category;
    }

    @Override
    public boolean delete(Integer categoryId) {
        return removeById(categoryId);
    }
}