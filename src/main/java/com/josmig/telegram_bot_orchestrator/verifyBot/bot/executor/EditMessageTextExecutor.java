package com.josmig.telegram_bot_orchestrator.verifyBot.bot.executor;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageText;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class EditMessageTextExecutor implements TelegramMethodExecutor<EditMessageText> {

  @Override
  public Class<EditMessageText> getSupportedClass() {
    return EditMessageText.class;
  }

  @Override
  public void execute(TelegramLongPollingBot bot, EditMessageText method) throws TelegramApiException {
    bot.execute(method);
  }
}