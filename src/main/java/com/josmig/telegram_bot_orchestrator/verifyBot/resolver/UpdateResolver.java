package com.josmig.telegram_bot_orchestrator.verifyBot.resolver;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class UpdateResolver {

  public List<PartialBotApiMethod<?>> resolveCallback(Update update) {
    log.info("Resolviendo update {}", update);
    return null;
  }

  private UpdateResolver getHandlerByUpdate(Update update) {
    return null;
  }
}