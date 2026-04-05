package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.START_QUIZ;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserState;
import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.messages.WelcomeMessageProvider;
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

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(Long chatId, String message) {
    log.info("Iniciando flujo de bienvenida para usuario: {}", chatId);
    log.debug("Mensaje recibido: {}", message);


    List<PartialBotApiMethod<? extends Serializable>> welcomeMessage = welcomeMessageProvider.welcomeMessage(chatId);

    log.debug("Mensaje de bienvenida generado: {}", welcomeMessage.getFirst());
    log.debug("Menú generado para el usuario");

    return welcomeMessage;
  }

  @Override
  public UserState operatedBotState() {
    return UserState.START;
  }

  @Override
  public List<String> operatedCallBackQuery() {
    return List.of(
      START_QUIZ
    );
  }
}