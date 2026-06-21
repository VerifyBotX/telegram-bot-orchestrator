package com.josmig.telegram_bot_orchestrator.verifyBot.resolver;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.UserDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Slf4j
@Component
@RequiredArgsConstructor
public class MessageResolver {

  private final List<CommandHandler> handlers;

  public List<PartialBotApiMethod<?>> resolveMessage(UserDTO user, String message) {
    var telegramId = user.telegramId();
    UserStateEnum stateEnum = user.currentState();

    log.info("[MessageResolver] Resolviendo mensaje '{}' en estado '{}', usuario: {}",
      message, stateEnum, telegramId);

    return getHandlerByState(stateEnum).handle(telegramId, message);
  }

  private CommandHandler getHandlerByState(UserStateEnum stateEnum) {
    return handlers.stream()
      .filter(h -> h.operatedBotState() == stateEnum)
      .findAny()
      .orElseThrow(() -> {
        log.error("[MessageResolver] No se encontró handler para estado: {}", stateEnum);
        return new UnsupportedOperationException("Estado no soportado: " + stateEnum);
      });
  }
}
