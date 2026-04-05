package com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.impl;

import java.io.Serializable;
import java.util.List;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.UpdateHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.ProcessedUpdate;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UpdateType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Component
@RequiredArgsConstructor
public class VoiceUpdateHandler implements UpdateHandler {

  @Override
  public boolean supports(ProcessedUpdate update) {
    return UpdateType.VOICE.equals(update.getType());
  }

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(ProcessedUpdate update) {
    return List.of();
  }
}