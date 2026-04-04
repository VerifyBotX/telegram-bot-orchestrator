package com.josmig.telegram_bot_orchestrator.verifyBot.bot;

import com.josmig.telegram_bot_orchestrator.verifyBot.resolver.UpdateResolver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class BotFacade {

  private final UpdateResolver updateResolver;

  public List<PartialBotApiMethod<?>> processUpdate(Update update) {
    log.info("Procesando nueva actualizacion...");
    return updateResolver.resolveCallback(update);
  }
}