package com.demo.aitool.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.demo.aitool.entity.AiLabel;

import java.util.List;

/**
 * Service interface for AI Label
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
public interface AiLabelService extends IService<AiLabel> {

    /**
     * Finds all labels
     *
     * @return list of all labels
     */
    List<AiLabel> findAll();

    /**
     * Finds a label by ID
     *
     * @param labelId the label ID
     * @return the label or null if not found
     */
    AiLabel findById(Integer labelId);

    /**
     * Creates a new label
     *
     * @param label the label to create
     * @return the created label
     */
    AiLabel create(AiLabel label);

    /**
     * Updates an existing label
     *
     * @param labelId the label ID
     * @param label   the label data to update
     * @return the updated label
     */
    AiLabel update(Integer labelId, AiLabel label);

    /**
     * Deletes a label by ID
     *
     * @param labelId the label ID
     * @return true if deleted successfully
     */
    boolean delete(Integer labelId);

    /**
     * Checks if a label exists
     *
     * @param labelId the label ID
     * @return true if exists
     */
    boolean existsById(Integer labelId);

    /**
     * Validates that all label IDs exist
     *
     * @param labelIds the list of label IDs
     */
    void validateLabelsExist(List<Integer> labelIds);
}