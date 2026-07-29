package com.josmig.telegram_bot_orchestrator.verifyBot.bot.executor;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class SendMessageExecutor implements TelegramMethodExecutor<SendMessage> {

  @Override
  public Class<SendMessage> getSupportedClass() {
    return SendMessage.class;
  }

  @Override
  public void execute(TelegramLongPollingBot bot, SendMessage method) throws TelegramApiException {
    bot.execute(method);
  }
}