package com.josmig.telegram_bot_orchestrator.verifyBot.repository;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.AnswerScale;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAnswerScaleRepository extends JpaRepository<AnswerScale, Long> {
  Optional<AnswerScale> findByValue(Short value);
}
