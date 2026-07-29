package com.josmig.telegram_bot_orchestrator.verifyBot.resolver;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.ProcessedUpdate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Component
@RequiredArgsConstructor
public class CallbackResolver {

  private static final Logger logger = LogManager.getLogger(CallbackResolver.class);

  private final List<CommandHandler> handlers;

  public List<PartialBotApiMethod<?>> resolveCallback(ProcessedUpdate update) {
    String callback = update.getCallbackData();
    logger.info("Callback: '{}', chatId: {}", callback, update.getChatId());
    return getHandlerByCallback(callback).handle(update.getChatId(), callback);
  }

  private CommandHandler getHandlerByCallback(String callback) {
    return handlers.stream()
      .filter(h -> h.operatedCallBackQuery().stream()
        .anyMatch(operatedCallback -> callback.equals(operatedCallback) || callback.startsWith(operatedCallback)))
      .findAny()
      .orElseThrow(() -> {
        logger.error("No se encontró handler para callback: {}", callback);
        return new UnsupportedOperationException("Callback no soportado: " + callback);
      });
  }
}
