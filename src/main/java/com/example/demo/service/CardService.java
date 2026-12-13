
package com.example.demo.service;

import com.example.demo.dto.ActivateCardRequest;
import com.example.demo.dto.MessageResponse;
import com.example.demo.entity.VirtualCard;
import com.example.demo.repository.VirtualCardRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CardService {

    private final VirtualCardRepository virtualCardRepository;
    private final PasswordEncoder passwordEncoder;

    public CardService(
            VirtualCardRepository virtualCardRepository,
            PasswordEncoder passwordEncoder) {

        this.virtualCardRepository = virtualCardRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public MessageResponse activateCard(
            Long cardId,
            ActivateCardRequest request) {

        VirtualCard card = virtualCardRepository.findById(cardId)
                .orElseThrow(() ->
                        new RuntimeException("Card not found"));

        if (card.isActive()) {
            throw new RuntimeException("Card is already activated");
        }

        // Hash the PIN securely using BCrypt
        String hashedPin = passwordEncoder.encode(request.getPin());

        // Store only the hashed PIN
        card.setPinHash(hashedPin);

        // Activate the card
        card.setActive(true);

        virtualCardRepository.save(card);

        return new MessageResponse(
                "Card activated successfully"
        );
    }
}
