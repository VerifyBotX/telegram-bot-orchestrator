package com.josmig.telegram_bot_orchestrator.verifyBot.bot;

import com.josmig.telegram_bot_orchestrator.config.BotConfiguration;
import java.util.List;

import com.josmig.telegram_bot_orchestrator.verifyBot.bot.executor.TelegramExecutor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

@Slf4j
@Component
@RequiredArgsConstructor
public class Bot extends TelegramLongPollingBot {

  private final BotFacade botFacade;
  private final TelegramExecutor telegramExecutor;
  private final BotConfiguration botConfiguration;

  @Override
  public String getBotUsername() {
    return botConfiguration.getName();
  }

  @Override
  public String getBotToken( ) {
    return botConfiguration.getToken();
  }

  @Override
  public void onUpdateReceived(Update update) {
    log.info("Nuevo mensaje recibido, mensajeId={}", update.getUpdateId());
    List<PartialBotApiMethod<?>> responses = botFacade.processUpdate(update);
    for(PartialBotApiMethod<?> response : responses) {
      try {
        telegramExecutor.execute(this, response);
      }catch (Exception e) {
        log.error("Error ejecutando respuesta {}", response.getClass().getSimpleName(), e);
      }
    }
  }
}