package com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.impl;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.UpdateHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.messages.VerifyMessageBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.ProcessedUpdate;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.VerificationResultDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UpdateType;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IUserService;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IVerificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Slf4j
@Component
@RequiredArgsConstructor
public class VoiceUpdateHandler implements UpdateHandler {

  private final IUserService userService;
  private final IVerificationService verificationService;
  private final VerifyMessageBuilder verifyMessageBuilder;

  @Override
  public boolean supports(ProcessedUpdate update) {
    return UpdateType.VOICE.equals(update.getType());
  }

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(ProcessedUpdate update) {
    Long telegramId = update.getChatId();
    var user = userService.findOrCreateUser(telegramId);

    if (!UserStateEnum.VERIFYING_NEWS.equals(user.currentState())) {
      return List.of(verifyMessageBuilder.buildUnsupportedMediaMessage(telegramId));
    }

    try {
      List<PartialBotApiMethod<? extends Serializable>> messages = new ArrayList<>();
      messages.add(verifyMessageBuilder.extractingTextMessage(telegramId));

      VerificationResultDTO result = verificationService.verifyAudio(update.getFileId());
      userService.updateState(telegramId, UserStateEnum.START);
      messages.add(verifyMessageBuilder.buildResultMessage(telegramId, result));
      return messages;
    } catch (RuntimeException ex) {
      log.error("[VoiceUpdateHandler] Error verificando nota de voz para usuario {}", telegramId, ex);
      userService.updateState(telegramId, UserStateEnum.START);
      return List.of(verifyMessageBuilder.buildErrorMessage(telegramId, "No pude procesar la nota de voz enviada."));
    }
  }
}
