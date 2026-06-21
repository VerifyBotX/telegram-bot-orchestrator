package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.QUIZ_ANSWER_PREFIX;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.QUIZ_FALSE;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.QUIZ_TRUE;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.START_QUIZ;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.messages.QuizMessageBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.QuizProgressDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.QuizQuestionDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IQuizService;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IUserService;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Slf4j
@Component
@RequiredArgsConstructor
public class QuizCommandHandler implements CommandHandler {

  private static final int TOTAL_QUESTIONS = 5;

  private final IQuizService quizService;
  private final IUserService userService;
  private final QuizMessageBuilder quizMessageBuilder;

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(
    Long telegramId,
    String callbackData
  ) {
    try {
      if (START_QUIZ.equals(callbackData)) {
        QuizQuestionDTO firstQuestion = quizService.startQuiz(telegramId, TOTAL_QUESTIONS);
        userService.updateState(telegramId, UserStateEnum.PLAYING_QUIZ);
        return new ArrayList<>(quizMessageBuilder.buildIntroMessages(telegramId, firstQuestion));
      }

      ParsedQuizAnswer parsedAnswer = parseAnswer(callbackData);
      QuizProgressDTO progress = quizService.submitAnswer(
        telegramId,
        parsedAnswer.newsId(),
        parsedAnswer.answer()
      );

      List<PartialBotApiMethod<? extends Serializable>> messages = new ArrayList<>();
      messages.add(quizMessageBuilder.buildAnswerFeedback(telegramId, progress.answerCorrect()));

      if (progress.completed()) {
        userService.updateState(telegramId, UserStateEnum.START);
        messages.add(
          quizMessageBuilder.buildFinishedMessage(
            telegramId,
            progress.scoreCorrect(),
            progress.totalQuestions()
          )
        );
        return messages;
      }

      messages.add(
        quizMessageBuilder.buildQuestionMessage(
          telegramId,
          progress.nextQuestion().orElseThrow()
        )
      );
      return messages;
    } catch (IllegalArgumentException | IllegalStateException ex) {
      log.warn(
        "[QuizHandler] No se pudo procesar cuestionario para usuario {}: {}",
        telegramId,
        ex.getMessage()
      );
      return List.of(quizMessageBuilder.buildErrorMessage(telegramId, ex.getMessage()));
    }
  }

  @Override
  public UserStateEnum operatedBotState() {
    return UserStateEnum.PLAYING_QUIZ;
  }

  @Override
  public List<String> operatedCallBackQuery() {
    return List.of(START_QUIZ);
  }

  private boolean supportsCallback(String callback) {
    return START_QUIZ.equals(callback)
      || callback != null && callback.startsWith(QUIZ_ANSWER_PREFIX);
  }

  private ParsedQuizAnswer parseAnswer(String callback) {
    if (callback == null || !callback.startsWith(QUIZ_ANSWER_PREFIX)) {
      throw new IllegalArgumentException("Callback de cuestionario no soportado");
    }

    String payload = callback.substring(QUIZ_ANSWER_PREFIX.length());
    String[] parts = payload.split(":");
    if (parts.length != 2) {
      throw new IllegalArgumentException("Formato de respuesta inválido");
    }

    Long newsId;
    try {
      newsId = Long.valueOf(parts[0]);
    } catch (NumberFormatException ex) {
      throw new IllegalArgumentException("Identificador de noticia inválido", ex);
    }

    boolean answer = switch (parts[1]) {
      case QUIZ_TRUE -> true;
      case QUIZ_FALSE -> false;
      default -> throw new IllegalArgumentException("Respuesta de cuestionario inválida");
    };

    return new ParsedQuizAnswer(newsId, answer);
  }

  private record ParsedQuizAnswer(Long newsId, boolean answer) {
  }
}
