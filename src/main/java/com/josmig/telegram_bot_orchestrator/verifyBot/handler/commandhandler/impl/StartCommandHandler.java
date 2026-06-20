package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.BACK_TO_MENU;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.START_QUIZ;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.messages.WelcomeMessageProvider;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IUserService;
import java.io.Serializable;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Slf4j
@Component
@RequiredArgsConstructor
public class StartCommandHandler implements CommandHandler {

  private final WelcomeMessageProvider welcomeMessageProvider;
  private final IUserService iUserService;

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(Long telegramId, String message) {
    log.info("---- START ----");

    if (BACK_TO_MENU.equals(message)) {
      log.info("---- MENU PRINCIPAL ----");
      iUserService.updateState(telegramId, UserStateEnum.START);
      return welcomeMessageProvider.backToMenu(telegramId);
    }

    return welcomeMessageProvider.welcomeMessage(telegramId);
  }

  @Override
  public UserStateEnum operatedBotState() {
    return UserStateEnum.START;
  }

  @Override
  public List<String> operatedCallBackQuery() {
    return List.of(START_QUIZ, BACK_TO_MENU);
  }
}