//package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;
//
//import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
//import com.josmig.telegram_bot_orchestrator.verifyBot.messages.GuideMessageBuilder;
//import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserState;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Component;
//import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
//
//import java.io.Serializable;
//import java.util.List;
//
//@Component
//@RequiredArgsConstructor
//public class GuideCommandHandler implements CommandHandler {
//
//  private final GuideMessageBuilder guideMessageBuilder;
//
//  @Override
//  public List<PartialBotApiMethod<? extends Serializable>> handle(User user, String message) {
//    user.setBotStateEnum(UserState.READING_GUIDE);
//    return switch (message) {
//      case GUIDE_1 -> guideMessageBuilder.buildGuide1(user);
//      case GUIDE_2 -> guideMessageBuilder.buildGuide2(user);
//      case GUIDE_3 -> guideMessageBuilder.buildGuide3(user);
//      case GUIDE_4 -> guideMessageBuilder.buildGuide4(user);
//      default -> throw new IllegalArgumentException("Callback desconocido: " + message);
//    };
//  }
//
//  @Override
//  public UserState operatedBotState() {
//    return UserState.READING_GUIDE;
//  }
//
//  @Override
//  public List<String> operatedCallBackQuery() {
//    return List.of(
//      GUIDE_1,
//      GUIDE_2,
//      GUIDE_3,
//      GUIDE_4
//    );
//  }
//}