package com.demo.aitool.controller;

import com.demo.aitool.entity.AiLabel;
import com.demo.aitool.service.AiLabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for AI Label operations
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@RestController
@RequestMapping("/api/labels")
public class AiLabelController {

    @Autowired
    private AiLabelService labelService;

    /**
     * Retrieves all labels
     *
     * @return list of all labels
     */
    @GetMapping
    public ResponseEntity<List<AiLabel>> getAllLabels() {
        return ResponseEntity.ok(labelService.findAll());
    }

    /**
     * Retrieves a label by ID
     *
     * @param labelId the label ID
     * @return the label if found, 404 otherwise
     */
    @GetMapping("/{labelId}")
    public ResponseEntity<AiLabel> getLabelById(@PathVariable Integer labelId) {
        AiLabel label = labelService.findById(labelId);
        if (label == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(label);
    }

    /**
     * Creates a new label
     *
     * @param label the label to create
     * @return the created label
     */
    @PostMapping
    public ResponseEntity<AiLabel> createLabel(@RequestBody AiLabel label) {
        return ResponseEntity.ok(labelService.create(label));
    }

    /**
     * Updates an existing label
     *
     * @param labelId the label ID
     * @param label   the label data to update
     * @return the updated label
     */
    @PutMapping("/{labelId}")
    public ResponseEntity<AiLabel> updateLabel(@PathVariable Integer labelId, @RequestBody AiLabel label) {
        AiLabel existingLabel = labelService.findById(labelId);
        if (existingLabel == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(labelService.update(labelId, label));
    }

    /**
     * Deletes a label by ID
     *
     * @param labelId the label ID
     * @return 200 if deleted, 404 if not found
     */
    @DeleteMapping("/{labelId}")
    public ResponseEntity<Void> deleteLabel(@PathVariable Integer labelId) {
        AiLabel existingLabel = labelService.findById(labelId);
        if (existingLabel == null) {
            return ResponseEntity.notFound().build();
        }
        labelService.delete(labelId);
        return ResponseEntity.ok().build();
    }
}