package com.josmig.telegram_bot_orchestrator.verifyBot.bot.executor;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class AnswerCallbackQueryExecutor implements TelegramMethodExecutor<AnswerCallbackQuery> {

  @Override
  public Class<AnswerCallbackQuery> getSupportedClass() {
    return AnswerCallbackQuery.class;
  }

  @Override
  public void execute(TelegramLongPollingBot bot, AnswerCallbackQuery method) throws TelegramApiException {
    bot.execute(method);
  }
}