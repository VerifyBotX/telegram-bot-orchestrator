package com.josmig.telegram_bot_orchestrator.verifyBot.repository;


import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.QuizSession;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

public interface IQuizSessionRepository
  extends JpaRepository<QuizSession, Long> {

  @Lock(LockModeType.PESSIMISTIC_WRITE)
  Optional<QuizSession>
  findFirstByUserTelegramIdAndStatusOrderByStartedAtDesc(
    Long telegramId,
    String status
  );
}
