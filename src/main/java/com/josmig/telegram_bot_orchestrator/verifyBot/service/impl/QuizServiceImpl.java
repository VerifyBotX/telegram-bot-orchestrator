package com.josmig.telegram_bot_orchestrator.verifyBot.service.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.QuizProgressDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.QuizQuestionDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.NewsVerification;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.QuizAnswer;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.QuizSession;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.User;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.INewsVerificationRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.IQuizAnswerRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.IQuizSessionRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.IUserRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IQuizService;
import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuizServiceImpl implements IQuizService {

  private static final int TOTAL_QUESTIONS = 6;

  private final IUserRepository userRepository;
  private final INewsVerificationRepository newsVerificationRepository;
  private final IQuizSessionRepository quizSessionRepository;
  private final IQuizAnswerRepository quizAnswerRepository;

  @Override
  @Transactional
  public QuizQuestionDTO startQuiz(Long telegramId) {
    long availableQuestions = newsVerificationRepository.count();
    if (availableQuestions == 0) {
      throw new IllegalStateException("No hay noticias disponibles");
    }

    int totalQuestions = (int) Math.min(TOTAL_QUESTIONS, availableQuestions);
    NewsVerification firstQuestion = newsVerificationRepository
      .findRandomNews()
      .orElseThrow(() -> new IllegalStateException("No hay noticias disponibles"));

    abandonActiveSession(telegramId);
    User user = getOrCreateUser(telegramId);
    quizSessionRepository.save(QuizSession.start(user, totalQuestions));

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

  private NewsVerification findNextQuestion(QuizSession session) {
    List<Long> answeredNewsIds = quizAnswerRepository.findBySessionId(session.getId()).stream()
      .map(answer -> answer.getNews().getId())
      .toList();

    if (answeredNewsIds.isEmpty()) {
      return newsVerificationRepository.findRandomNews()
        .orElseThrow(() -> new IllegalStateException("No hay noticias disponibles"));
    }

    return newsVerificationRepository.findRandomNewsExcluding(answeredNewsIds)
      .orElseThrow(() -> new IllegalStateException("No hay mas noticias disponibles para el cuestionario"));
  }
}
