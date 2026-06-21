package com.josmig.telegram_bot_orchestrator.verifyBot.repository;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.NewsVerification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface INewsVerificationRepository
  extends JpaRepository<NewsVerification, Long> {
}