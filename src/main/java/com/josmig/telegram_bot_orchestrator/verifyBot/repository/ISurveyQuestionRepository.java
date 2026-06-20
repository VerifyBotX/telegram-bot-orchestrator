package com.josmig.telegram_bot_orchestrator.verifyBot.repository;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.SurveyQuestion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISurveyQuestionRepository extends JpaRepository<SurveyQuestion, Long> {
  List<SurveyQuestion> findByIsActiveTrueOrderByPositionAsc();
}
