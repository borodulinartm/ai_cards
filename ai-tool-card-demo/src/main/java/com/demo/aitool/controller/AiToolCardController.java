package com.demo.aitool.controller;

import com.demo.aitool.entity.AiToolCard;
import com.demo.aitool.service.AiToolCardService;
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
 * REST controller for AI Tool Card operations
 *
 * @author Borodulin Artem
 * @since 2026-03-16
 */
@RestController
@RequestMapping("/api/cards")
public class AiToolCardController {

    @Autowired
    private AiToolCardService cardService;

    /**
     * Retrieves all tool cards with labels
     *
     * @return list of all tool cards
     */
    @GetMapping
    public ResponseEntity<List<AiToolCard>> getAllCards() {
        return ResponseEntity.ok(cardService.findAll());
    }

    /**
     * Retrieves tool cards by category ID
     *
     * @param categoryId the category ID
     * @return list of tool cards in the category
     */
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<AiToolCard>> getCardsByCategory(@PathVariable Integer categoryId) {
        return ResponseEntity.ok(cardService.findByCategoryId(categoryId));
    }

    /**
     * Retrieves a tool card by ID
     *
     * @param cardId the card ID
     * @return the tool card if found, 404 otherwise
     */
    @GetMapping("/{cardId}")
    public ResponseEntity<AiToolCard> getCardById(@PathVariable Integer cardId) {
        AiToolCard card = cardService.findById(cardId);
        if (card == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(card);
    }

    /**
     * Creates a new tool card
     *
     * @param card the tool card to create
     * @return the created tool card
     */
    @PostMapping
    public ResponseEntity<AiToolCard> createCard(@RequestBody AiToolCard card) {
        return ResponseEntity.ok(cardService.create(card));
    }

    /**
     * Updates an existing tool card
     *
     * @param cardId the card ID
     * @param card   the tool card data to update
     * @return the updated tool card
     */
    @PutMapping("/{cardId}")
    public ResponseEntity<AiToolCard> updateCard(@PathVariable Integer cardId, @RequestBody AiToolCard card) {
        AiToolCard existingCard = cardService.findById(cardId);
        if (existingCard == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cardService.update(cardId, card));
    }

    /**
     * Deletes a tool card by ID
     *
     * @param cardId the card ID
     * @return 200 if deleted, 404 if not found
     */
    @DeleteMapping("/{cardId}")
    public ResponseEntity<Void> deleteCard(@PathVariable Integer cardId) {
        AiToolCard existingCard = cardService.findById(cardId);
        if (existingCard == null) {
            return ResponseEntity.notFound().build();
        }
        cardService.delete(cardId);
        return ResponseEntity.ok().build();
    }
}