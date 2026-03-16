package com.demo.aitool.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.demo.aitool.entity.AiCategoryCard;

import java.util.List;

public interface AiCategoryCardService extends IService<AiCategoryCard> {

    List<AiCategoryCard> findAll();

    AiCategoryCard findById(Integer categoryId);

    AiCategoryCard create(AiCategoryCard category);

    AiCategoryCard update(Integer categoryId, AiCategoryCard category);

    boolean delete(Integer categoryId);
}