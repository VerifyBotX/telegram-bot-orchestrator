package com.josmig.telegram_bot_orchestrator.verifyBot.bot;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.TelegramBotHandler;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

@Slf4j
@Component
@RequiredArgsConstructor
public class BotFacade {

  private final TelegramBotHandler handler;

  public List<PartialBotApiMethod<?>> processUpdate(Update update) {
    log.info("Procesando nueva noticia a verificar...");
    return handler.processMessage(update);
  }
}