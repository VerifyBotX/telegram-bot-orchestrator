package com.josmig.telegram_bot_orchestrator.verifyBot.repository;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.SurveyResponse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISurveyResponseRepository extends JpaRepository<SurveyResponse, Long> {
  long countBySessionId(Long sessionId);
}
