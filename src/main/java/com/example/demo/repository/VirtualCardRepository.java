package com.example.demo.repository;

import com.example.demo.entity.VirtualCard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VirtualCardRepository
        extends JpaRepository<VirtualCard, Long> {

    Optional<VirtualCard> findByCardNumber(String cardNumber);

    boolean existsByCardNumber(String cardNumber);
}