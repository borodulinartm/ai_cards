package com.demo.aitool.controller;

import com.demo.aitool.entity.AiToolCard;
import com.demo.aitool.service.AiToolCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class AiToolCardController {

    @Autowired
    private AiToolCardService cardService;

    @GetMapping
    public ResponseEntity<List<AiToolCard>> getAllCards() {
        return ResponseEntity.ok(cardService.findAll());
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<AiToolCard>> getCardsByCategory(@PathVariable Integer categoryId) {
        return ResponseEntity.ok(cardService.findByCategoryId(categoryId));
    }

    @GetMapping("/{cardId}")
    public ResponseEntity<AiToolCard> getCardById(@PathVariable Integer cardId) {
        AiToolCard card = cardService.findById(cardId);
        if (card == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(card);
    }

    @PostMapping
    public ResponseEntity<AiToolCard> createCard(@RequestBody AiToolCard card) {
        return ResponseEntity.ok(cardService.create(card));
    }

    @PutMapping("/{cardId}")
    public ResponseEntity<AiToolCard> updateCard(@PathVariable Integer cardId, @RequestBody AiToolCard card) {
        AiToolCard existingCard = cardService.findById(cardId);
        if (existingCard == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cardService.update(cardId, card));
    }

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