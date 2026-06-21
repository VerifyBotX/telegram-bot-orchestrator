package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.NEUTRAL;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.SATISFIED;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.SURVEY;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.UNSATISFIED;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.VERY_SATISFIED;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.SurveyProgressDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.ISurveyService;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IUserService;
import java.io.Serializable;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
@RequiredArgsConstructor
public class SurveyCommandHandler implements CommandHandler {

  private static final Logger log = LoggerFactory.getLogger(SurveyCommandHandler.class);

  private final ISurveyService surveyService;
  private final IUserService userService;

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(Long telegramId, String message) {
    try {
      if (SURVEY.equals(message)) {
        log.info("[SurveyHandler] Iniciando encuesta para usuario {}", telegramId);
        String firstQuestion = surveyService.startSurvey(telegramId);
        userService.updateState(telegramId, UserStateEnum.FEEDBACK_SURVEY);
        return List.of(buildQuestionMessage(telegramId, firstQuestion));
      }

      SurveyProgressDTO progress = surveyService.saveAnswer(telegramId, answerValue(message));
      if (progress.completed()) {
        log.info("[SurveyHandler] Encuesta completada por usuario {}", telegramId);
        userService.updateState(telegramId, UserStateEnum.START);
        return List.of(buildCompletionMessage(telegramId));
      }

      return List.of(buildQuestionMessage(telegramId, progress.nextQuestionText().orElseThrow()));
    } catch (IllegalArgumentException | IllegalStateException ex) {
      log.warn("[SurveyHandler] No se pudo procesar encuesta para usuario {}: {}", telegramId, ex.getMessage());
      return List.of(buildErrorMessage(telegramId));
    }
  }

  @Override
  public UserStateEnum operatedBotState() {
    return UserStateEnum.FEEDBACK_SURVEY;
  }

  @Override
  public List<String> operatedCallBackQuery() {
    return List.of(SURVEY, VERY_SATISFIED, SATISFIED, NEUTRAL, UNSATISFIED);
  }

  private short answerValue(String callback) {
    return switch (callback) {
      case VERY_SATISFIED -> 4;
      case SATISFIED -> 3;
      case NEUTRAL -> 2;
      case UNSATISFIED -> 1;
      default -> throw new IllegalArgumentException("Callback de encuesta no soportado: " + callback);
    };
  }

  private SendMessage buildQuestionMessage(Long telegramId, String questionText) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText(questionText)
      .withReplyMarkup(MenuBuilder.likertScale())
      .build();
  }

  private SendMessage buildCompletionMessage(Long telegramId) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("Gracias por completar la encuesta.")
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();
  }

  private SendMessage buildErrorMessage(Long telegramId) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("No pude procesar la encuesta por ahora. Vuelve al menu e intentalo nuevamente.")
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();
  }
}
