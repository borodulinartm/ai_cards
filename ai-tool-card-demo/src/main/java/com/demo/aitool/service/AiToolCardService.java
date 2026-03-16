package com.demo.aitool.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.demo.aitool.entity.AiToolCard;

import java.util.List;

public interface AiToolCardService extends IService<AiToolCard> {

    List<AiToolCard> findAll();

    List<AiToolCard> findByCategoryId(Integer categoryId);

    AiToolCard findById(Integer cardId);

    AiToolCard create(AiToolCard card);

    AiToolCard update(Integer cardId, AiToolCard card);

    boolean delete(Integer cardId);
}