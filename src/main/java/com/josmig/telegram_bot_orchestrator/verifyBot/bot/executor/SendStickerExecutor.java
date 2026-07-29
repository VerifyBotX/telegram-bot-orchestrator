package com.josmig.telegram_bot_orchestrator.verifyBot.bot.executor;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendSticker;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class SendStickerExecutor implements TelegramMethodExecutor<SendSticker> {

  @Override
  public Class<SendSticker> getSupportedClass() {
    return SendSticker.class;
  }

  @Override
  public void execute(TelegramLongPollingBot bot, SendSticker method) throws TelegramApiException {
    bot.execute(method);
  }
}