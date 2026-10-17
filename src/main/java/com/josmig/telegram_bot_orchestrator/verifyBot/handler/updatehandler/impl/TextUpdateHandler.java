package com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.UpdateHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.ProcessedUpdate;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.MessageType;
import com.josmig.telegram_bot_orchestrator.verifyBot.resolver.MessageResolver;
import java.io.Serializable;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Component
@RequiredArgsConstructor
public class TextUpdateHandler implements UpdateHandler {

  private final MessageResolver messageResolver;

  @Override
  public boolean supports(ProcessedUpdate update) {
    return MessageType.TEXT.equals(update.getType());
  }

  @Override
  public List<PartialBotApiMethod<?>> handle(ProcessedUpdate update) {
    return messageResolver.resolveMessage(
            update.getChatId(),
            update.getText()
    );
  }
}