package com.josmig.telegram_bot_orchestrator.verifyBot.service.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.SurveyProgressDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.AnswerScale;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.SurveyQuestion;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.SurveyResponse;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.SurveySession;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.User;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.IAnswerScaleRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.ISurveyQuestionRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.ISurveyResponseRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.ISurveySessionRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.IUserRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.ISurveyService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SurveyServiceImpl implements ISurveyService {

  private final IUserRepository userRepository;
  private final ISurveySessionRepository surveySessionRepository;
  private final ISurveyQuestionRepository surveyQuestionRepository;
  private final ISurveyResponseRepository surveyResponseRepository;
  private final IAnswerScaleRepository answerScaleRepository;

  @Override
  @Transactional
  public String startSurvey(Long telegramId) {
    List<SurveyQuestion> questions = getActiveQuestions();
    abandonActiveSession(telegramId);

    User user = getOrCreateUser(telegramId);
    surveySessionRepository.save(SurveySession.start(user));

    return questions.getFirst().getQuestionText();
  }

  @Override
  @Transactional
  public SurveyProgressDTO saveAnswer(Long telegramId, short answerValue) {
    SurveySession session = getActiveSession(telegramId);
    List<SurveyQuestion> questions = getActiveQuestions();
    long answeredQuestions = surveyResponseRepository.countBySessionId(session.getId());

    if (answeredQuestions >= questions.size()) {
      session.complete();
      surveySessionRepository.save(session);
      return SurveyProgressDTO.finished();
    }

    SurveyQuestion currentQuestion = questions.get((int) answeredQuestions);
    AnswerScale answerScale = answerScaleRepository.findByValue(answerValue)
      .orElseThrow(() -> new IllegalStateException("Escala de respuesta no encontrada: " + answerValue));

    surveyResponseRepository.save(SurveyResponse.create(session, currentQuestion, answerScale));

    int nextQuestionIndex = (int) answeredQuestions + 1;
    if (nextQuestionIndex >= questions.size()) {
      session.complete();
      surveySessionRepository.save(session);
      return SurveyProgressDTO.finished();
    }

    return SurveyProgressDTO.next(questions.get(nextQuestionIndex).getQuestionText());
  }

  private void abandonActiveSession(Long telegramId) {
    surveySessionRepository
      .findFirstByUserTelegramIdAndStatusOrderByStartedAtDesc(telegramId, SurveySession.IN_PROGRESS)
      .ifPresent(session -> {
        session.abandon();
        surveySessionRepository.save(session);
      });
  }

  private SurveySession getActiveSession(Long telegramId) {
    return surveySessionRepository
      .findFirstByUserTelegramIdAndStatusOrderByStartedAtDesc(telegramId, SurveySession.IN_PROGRESS)
      .orElseThrow(() -> new IllegalStateException("No hay encuesta activa para el usuario: " + telegramId));
  }

  private List<SurveyQuestion> getActiveQuestions() {
    List<SurveyQuestion> questions = surveyQuestionRepository.findByIsActiveTrueOrderByPositionAsc();
    if (questions.isEmpty()) {
      throw new IllegalStateException("No hay preguntas activas configuradas para la encuesta");
    }
    return questions;
  }

  private User getOrCreateUser(Long telegramId) {
    return userRepository.getByTelegramId(telegramId)
      .orElseGet(() -> userRepository.save(User.createNewTelegramUser(telegramId)));
  }
}
