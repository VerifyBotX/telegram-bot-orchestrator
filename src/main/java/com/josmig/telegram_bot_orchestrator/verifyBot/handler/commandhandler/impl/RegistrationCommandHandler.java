//package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;
//
//import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
//import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserState;
//import lombok.RequiredArgsConstructor;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//import org.springframework.stereotype.Component;
//import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
//
//import java.io.Serializable;
//import java.util.ArrayList;
//import java.util.List;
//
//import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.OPEN_NAME_SETTINGS;
//
//@Component
//@RequiredArgsConstructor
//public class RegistrationCommandHandler implements CommandHandler {
//
//  private static final Logger logger = LogManager.getLogger(RegistrationCommandHandler.class);
//
//  private final QuizMessageBuilder quizMessageBuilder;
//  private final IUserRepository userRepository;
//
//  @Override
//  public List<PartialBotApiMethod<? extends Serializable>> handle(User user, String callbackData) {
//    long userId = user.getChatId();
//    logger.info("[RegistrationHandler] CallbackData recibido: '{}' de usuario: {}", callbackData, userId);
//
//    if (user.getBotStateEnum() != UserState.ENTER_NAME) {
//      user.setBotStateEnum(StateEnum.ENTER_NAME);
//      userRepository.save(user);
//    }
//
//    switch (callbackData) {
//      case OPEN_NAME_SETTINGS -> {
//        return new ArrayList<>(quizMessageBuilder.buildNameSettingsMenuMessage(user));
//      }
//      case START_NAME_UPDATE -> {
//        user.setBotStateEnum(StateEnum.ENTER_NAME);
//        return new ArrayList<>(quizMessageBuilder.buildRequestNameInputMessages(user));
//      }
//      case CANCEL_NAME_UPDATE -> {
//        logger.info("[RegistrationHandler] El nombre del usuario: {}, no ha sido actualizado", userId);
//        user.setBotStateEnum(UserState.START);
//        return new ArrayList<>(quizMessageBuilder.buildNameChangeCancelledMessage(user));
//      }
//      case null, default -> {
//        user.setBotStateEnum(UserState.START);
//        user.setName(callbackData);
//        userRepository.save(user);
//        logger.info("[RegistrationHandler] El nombre del usuario: {}, ha sido actualizado {}", userId, callbackData);
//        return new ArrayList<>(quizMessageBuilder.buildNameUpdatedConfirmation(user, callbackData));
//      }
//    }
//  }
//
//  @Override
//  public UserState operatedBotState() {
//    return UserState.ENTER_NAME;
//  }
//
//  @Override
//  public List<String> operatedCallBackQuery() {
//    return List.of(OPEN_NAME_SETTINGS, START_NAME_UPDATE, CANCEL_NAME_UPDATE);
//  }
//}