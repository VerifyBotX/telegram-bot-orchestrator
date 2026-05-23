//package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;

//import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserState;
//import lombok.RequiredArgsConstructor;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//import org.springframework.stereotype.Component;
//import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

//import java.io.Serializable;
//import java.util.List;

//@Component
//@RequiredArgsConstructor
//public class QuizCommandHandler implements CommandHandler {

//  private static final Logger logger = LogManager.getLogger(QuizCommandHandler.class);

//  private final IQuizStartService quizStartService;
//  private final IQuizAnswerService quizAnswerService;
//  private final IUserStateService userStateService;
//  private final QuizCallbackUtils quizCallbackUtils;

//  @Override
//  public List<PartialBotApiMethod<? extends Serializable>> handle(User user, String callbackData) {
//    Long userId = user.getChatId();
//    logger.info("[QuizHandler] CallbackData recibido: '{}' de usuario: {}", callbackData, userId);

//    if (user.getBotStateEnum() != StateEnum.PLAYING_QUIZ) {
//      userStateService.setUserStateToPlaying(user);
//    }

//    if (Boolean.TRUE.equals(quizCallbackUtils.isStartQuizCallback(callbackData))) {
//      logger.info("[QuizHandler] Inicio de cuestionario para usuario: {}", userId);
//      return quizStartService.start(user);
//    }

//    if (Boolean.TRUE.equals(quizCallbackUtils.isQuizAnswerCallback(callbackData))) {
//      return quizAnswerService.processAnswer(user, callbackData);
//    }

//    logger.warn("[QuizHandler] CallbackData no reconocido '{}' para usuario {}", callbackData, userId);
//    return List.of();
//  }

//  @Override
//  public UserState operatedBotState() {
//    return UserState.PLAYING_QUIZ;
//  }

//  @Override
//  public List<String> operatedCallBackQuery() {
//    return quizCallbackUtils.supportedCallbacks();
//  }
//}