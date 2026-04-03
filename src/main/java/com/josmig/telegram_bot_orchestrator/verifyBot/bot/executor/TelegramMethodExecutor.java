package com.josmig.telegram_bot_orchestrator.verifyBot.bot.executor;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public interface TelegramMethodExecutor<T extends PartialBotApiMethod<?>> {

  Class<T> getSupportedClass();
  void execute(TelegramLongPollingBot bot, T method) throws TelegramApiException;
}