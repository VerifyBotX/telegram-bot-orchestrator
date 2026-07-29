package com.josmig.telegram_bot_orchestrator.verifyBot.bot;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.updates.DeleteWebhook;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Slf4j
@Component
@RequiredArgsConstructor
public class BotInitializer {

  private final Bot bot;

  @EventListener(ApplicationReadyEvent.class)
  public void startBot() {
    try {
      registerBot();
      log.info("Bot registrado y listo para recibir mensajes.");
    } catch (TelegramApiException e) {
      log.error("Error al registrar el bot", e);
    }
  }

  private void registerBot() throws TelegramApiException {
    TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
    bot.execute(new DeleteWebhook());
    botsApi.registerBot(bot);
  }
}