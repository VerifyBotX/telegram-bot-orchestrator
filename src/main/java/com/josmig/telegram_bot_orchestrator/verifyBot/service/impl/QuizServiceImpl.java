package com.josmig.telegram_bot_orchestrator.verifyBot.service.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.QuizProgressDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.QuizQuestionDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.NewsVerification;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.QuizAnswer;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.QuizSession;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.User;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.INewsVerificationRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.IQuizAnswerRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.IQuizSessionRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.IUserRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IQuizService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class QuizServiceImpl implements IQuizService {

  private final IUserRepository userRepository;
  private final INewsVerificationRepository newsVerificationRepository;
  private final IQuizSessionRepository quizSessionRepository;
  private final IQuizAnswerRepository quizAnswerRepository;

  @Override
  @Transactional
  public QuizQuestionDTO startQuiz(Long telegramId, int totalQuestions) {
    List<NewsVerification> availableNews = newsVerificationRepository.findAll();

    abandonActiveSession(telegramId);
    User user = getOrCreateUser(telegramId);
    //quizSessionRepository.save(QuizSession.start(user, totalQuestions));

    NewsVerification firstQuestion = randomQuestion(availableNews);
    return toQuestionDTO(firstQuestion, 1, totalQuestions);
  }

  @Override
  @Transactional
  public QuizProgressDTO submitAnswer(Long telegramId, Long newsId, boolean userAnswer) {
    QuizSession session = getActiveSession(telegramId);

    if (quizAnswerRepository.existsBySessionIdAndNewsId(session.getId(), newsId)) {
      throw new IllegalStateException("Esta pregunta ya fue respondida");
    }

    NewsVerification news = newsVerificationRepository.findById(newsId)
      .orElseThrow(() -> new IllegalArgumentException("Noticia no encontrada: " + newsId));

    QuizAnswer answer = QuizAnswer.create(session, news, userAnswer);
    quizAnswerRepository.save(answer);

    session.addScoreIfCorrect(answer.isCorrect());
    long answeredQuestions = quizAnswerRepository.countBySessionId(session.getId());

    if (answeredQuestions >= session.getTotalQuestions()) {
      session.complete();
      quizSessionRepository.save(session);
      return QuizProgressDTO.finished(
        answer.isCorrect(),
        session.getScoreCorrect(),
        session.getTotalQuestions()
      );
    }

    NewsVerification nextQuestion = findNextQuestion(session);
    quizSessionRepository.save(session);

    return QuizProgressDTO.next(
      answer.isCorrect(),
      session.getScoreCorrect(),
      session.getTotalQuestions(),
      toQuestionDTO(
        nextQuestion,
        (int) answeredQuestions + 1,
        session.getTotalQuestions()
      )
    );
  }

  private NewsVerification findNextQuestion(QuizSession session) {
    Set<Long> answeredNewsIds = new HashSet<>(
      quizAnswerRepository.findBySessionId(session.getId()).stream()
        .map(answer -> answer.getNews().getId())
        .toList()
    );

    List<NewsVerification> candidates = newsVerificationRepository.findAll().stream()
      .filter(news -> !answeredNewsIds.contains(news.getId()))
      .toList();

    if (candidates.isEmpty()) {
      throw new IllegalStateException("No hay más noticias disponibles para el cuestionario");
    }

    return randomQuestion(candidates);
  }

  private NewsVerification randomQuestion(List<NewsVerification> questions) {
    List<NewsVerification> shuffledQuestions = new ArrayList<>(questions);
    Collections.shuffle(shuffledQuestions);
    return shuffledQuestions.getFirst();
  }

  private QuizQuestionDTO toQuestionDTO(
    NewsVerification news,
    int questionNumber,
    int totalQuestions
  ) {
    return new QuizQuestionDTO(
      news.getId(),
      news.getTitle(),
      news.getContent(),
      questionNumber,
      totalQuestions
    );
  }

  private void abandonActiveSession(Long telegramId) {
    quizSessionRepository
      .findFirstByUserTelegramIdAndStatusOrderByStartedAtDesc(telegramId, QuizSession.IN_PROGRESS)
      .ifPresent(session -> {
        session.abandon();
        quizSessionRepository.save(session);
      });
  }

  private QuizSession getActiveSession(Long telegramId) {
    return quizSessionRepository
      .findFirstByUserTelegramIdAndStatusOrderByStartedAtDesc(telegramId, QuizSession.IN_PROGRESS)
      .orElseThrow(() -> new IllegalStateException("No hay cuestionario activo para el usuario"));
  }

  private User getOrCreateUser(Long telegramId) {
    return userRepository.getByTelegramId(telegramId)
      .orElseGet(() -> userRepository.save(User.createNewTelegramUser(telegramId)));
  }
}
