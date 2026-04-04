package com.josmig.telegram_bot_orchestrator.verifyBot.resolver;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler.UpdateHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.mapper.UpdateMapper;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.ProcessedUpdate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

@Slf4j
@Component
@RequiredArgsConstructor
public class UpdateResolver {

  private final List<UpdateHandler> updateHandlers;
  private final UpdateMapper updateMapper;

  public List<PartialBotApiMethod<?>> resolveCallback(Update update) {
    ProcessedUpdate processedUpdate = updateMapper.toDto(update);
    log.info("Resolviendo update {}, type={}",
      processedUpdate.getUsername(), processedUpdate.getType());
    return getHandlerByUpdate(processedUpdate).handle(processedUpdate);
  }

  private UpdateHandler getHandlerByUpdate(ProcessedUpdate update) {
    return updateHandlers.stream()
      .filter(h -> h.supports(update))
      .findFirst()
      .orElseThrow(
        () -> new UnsupportedOperationException("Error: tipo de mensaje no soportado, chatId: " + update.getChatId())
      );
  }
}