package com.josmig.telegram_bot_orchestrator.verifyBot.repository;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IUserRepository extends JpaRepository<User, Integer> {
  Optional<User> getByTelegramId(long telegramId );
}