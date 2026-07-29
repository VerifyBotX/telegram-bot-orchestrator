package com.josmig.telegram_bot_orchestrator.verifyBot.repository;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.QuizAnswer;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IQuizAnswerRepository
  extends JpaRepository<QuizAnswer, Long> {

  long countBySessionId(Long sessionId);

  boolean existsBySessionIdAndNewsId(
    Long sessionId,
    Long newsId
  );

  List<QuizAnswer> findBySessionId(Long sessionId);
}
