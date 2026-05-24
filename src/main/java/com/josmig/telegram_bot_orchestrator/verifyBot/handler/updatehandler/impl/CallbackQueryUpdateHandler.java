package com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.UpdateHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.ProcessedUpdate;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UpdateType;
import java.io.Serializable;
import java.util.List;

import com.josmig.telegram_bot_orchestrator.verifyBot.resolver.CallbackResolver;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.impl.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Slf4j
@Component
@RequiredArgsConstructor
public class CallbackQueryUpdateHandler implements UpdateHandler {

  private final CallbackResolver callbackResolver;
  private final UserServiceImpl userService;

  @Override
  public boolean supports(ProcessedUpdate update) {
    return UpdateType.CALLBACK.equals(update.getType());
  }

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(ProcessedUpdate update) {
    log.info("Callback recibido...");
    String callbackData = update.getCallbackData();
    Long telegramId = update.getChatId();
    userService.findOrCreateUser(telegramId);
    return List.of();
  }
}