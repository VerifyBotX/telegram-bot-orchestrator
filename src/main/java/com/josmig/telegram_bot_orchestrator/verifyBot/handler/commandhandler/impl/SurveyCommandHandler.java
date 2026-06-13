package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.*;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.SurveyAnswerTexts.SURVEY_ANSWER_1;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.SurveyAnswerTexts.SURVEY_ANSWER_2;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.SurveyAnswerTexts.SURVEY_ANSWER_3;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.SurveyAnswerTexts.SURVEY_ANSWER_4;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.SurveyAnswerTexts.SURVEY_ANSWER_5;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.SurveyAnswerTexts.SURVEY_ANSWER_6;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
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

  //private final SurveySessionService sessionService;
  //private final ISurveyAnswerRepository answerRepository;

  private static final Map<Integer, String> QUESTIONS = Map.of(
    1, SURVEY_ANSWER_1, 2, SURVEY_ANSWER_2,
    3, SURVEY_ANSWER_3, 4, SURVEY_ANSWER_4,
    5, SURVEY_ANSWER_5, 6, SURVEY_ANSWER_6
  );

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(Long telegramId, String message) {
    return List.of();
  }

  @Override
  public UserStateEnum operatedBotState() {
    return UserStateEnum.FEEDBACK_SURVEY;
  }

  @Override
  public List<String> operatedCallBackQuery() {
    return List.of(SURVEY, VERY_SATISFIED, SATISFIED, NEUTRAL, UNSATISFIED);
  }
}