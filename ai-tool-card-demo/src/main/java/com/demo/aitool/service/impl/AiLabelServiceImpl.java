package com.demo.aitool.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.demo.aitool.entity.AiLabel;
import com.demo.aitool.entity.AiToolCardLabel;
import com.demo.aitool.exception.BusinessException;
import com.demo.aitool.mapper.AiLabelMapper;
import com.demo.aitool.mapper.AiToolCardLabelMapper;
import com.demo.aitool.service.AiLabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service implementation for AI Label
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@Service
public class AiLabelServiceImpl extends ServiceImpl<AiLabelMapper, AiLabel> implements AiLabelService {

    @Autowired
    private AiToolCardLabelMapper toolCardLabelMapper;

    /**
     * Finds all labels
     *
     * @return list of all labels
     */
    @Override
    public List<AiLabel> findAll() {
        return list();
    }

    /**
     * Finds a label by ID
     *
     * @param labelId the label ID
     * @return the label or null if not found
     */
    @Override
    public AiLabel findById(Integer labelId) {
        return getById(labelId);
    }

    /**
     * Creates a new label
     *
     * @param label the label to create
     * @return the created label
     */
    @Override
    public AiLabel create(AiLabel label) {
        label.setCreateDate(LocalDateTime.now());
        label.setModifyDate(LocalDateTime.now());
        save(label);
        return label;
    }

    /**
     * Updates an existing label
     *
     * @param labelId the label ID
     * @param label   the label data to update
     * @return the updated label
     */
    @Override
    public AiLabel update(Integer labelId, AiLabel label) {
        AiLabel existingLabel = getById(labelId);
        if (existingLabel == null) {
            throw new BusinessException("Label not found with id: " + labelId);
        }
        label.setLabelId(labelId);
        label.setCreateDate(existingLabel.getCreateDate());
        label.setModifyDate(LocalDateTime.now());
        updateById(label);
        return label;
    }

    /**
     * Deletes a label by ID
     *
     * @param labelId the label ID
     * @return true if deleted successfully
     */
    @Override
    public boolean delete(Integer labelId) {
        AiLabel existingLabel = getById(labelId);
        if (existingLabel == null) {
            throw new BusinessException("Label not found with id: " + labelId);
        }
        LambdaQueryWrapper<AiToolCardLabel> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(AiToolCardLabel::getLabelId, labelId);
        long count = toolCardLabelMapper.selectCount(queryWrapper);
        if (count > 0) {
            throw new BusinessException("Cannot delete label. It is referenced by " + count + " tool card(s)");
        }
        return removeById(labelId);
    }

    /**
     * Checks if a label exists
     *
     * @param labelId the label ID
     * @return true if exists
     */
    @Override
    public boolean existsById(Integer labelId) {
        return getById(labelId) != null;
    }

    /**
     * Validates that all label IDs exist
     *
     * @param labelIds the list of label IDs
     */
    @Override
    public void validateLabelsExist(List<Integer> labelIds) {
        if (labelIds == null || labelIds.isEmpty()) {
            return;
        }
        for (Integer labelId : labelIds) {
            if (getById(labelId) == null) {
                throw new BusinessException("Label not found with id: " + labelId);
            }
        }
    }
}