package com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.UpdateHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.ProcessedUpdate;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UpdateType;
import com.josmig.telegram_bot_orchestrator.verifyBot.resolver.MessageResolver;
import java.io.Serializable;
import java.util.List;

import com.josmig.telegram_bot_orchestrator.verifyBot.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
@RequiredArgsConstructor
public class TextUpdateHandler implements UpdateHandler {

  private final MessageResolver messageResolver;
  private final IUserService userService;

  @Override
  public boolean supports(ProcessedUpdate update) {
    return UpdateType.TEXT.equals(update.getType());
  }

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(ProcessedUpdate update) {
    Long chatId = update.getChatId();
    String messageText = update.getText();
    var user = userService.findOrCreateUser(chatId);
    return messageResolver.resolveMessage(user, messageText);
  }
}