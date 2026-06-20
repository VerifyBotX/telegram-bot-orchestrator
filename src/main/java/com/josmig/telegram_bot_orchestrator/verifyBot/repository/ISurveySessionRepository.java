package com.josmig.telegram_bot_orchestrator.verifyBot.repository;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.SurveySession;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISurveySessionRepository extends JpaRepository<SurveySession, Long> {
  Optional<SurveySession> findFirstByUserTelegramIdAndStatusOrderByStartedAtDesc(
    Long telegramId,
    String status
  );
}
