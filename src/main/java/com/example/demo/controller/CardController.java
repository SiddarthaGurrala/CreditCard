
package com.example.demo.controller;

import com.example.demo.dto.ActivateCardRequest;
import com.example.demo.dto.MessageResponse;
import com.example.demo.service.CardService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping("/{cardId}/activate")
    public MessageResponse activateCard(
            @PathVariable Long cardId,
            @Valid @RequestBody ActivateCardRequest request) {

        return cardService.activateCard(cardId, request);
    }
}
