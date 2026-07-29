package com.josmig.telegram_bot_orchestrator.verifyBot.bot.executor;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class TelegramExecutor {
  private final Map<Class<?>, TelegramMethodExecutor<?>> executorMap;

  public TelegramExecutor(List<TelegramMethodExecutor<?>> executors) {
    this.executorMap = executors.stream()
      .collect(Collectors.toMap(
        TelegramMethodExecutor::getSupportedClass,
        Function.identity()
      ));
  }

  public void execute(TelegramLongPollingBot bot, PartialBotApiMethod<?> method)
    throws TelegramApiException
  {
    @SuppressWarnings("unchecked")
    TelegramMethodExecutor<PartialBotApiMethod<?>> executor =
      (TelegramMethodExecutor<PartialBotApiMethod<?>>)
        executorMap.get(method.getClass());

    if (executor == null) {
      throw new IllegalArgumentException(
        "Unsupported method type: " + method.getClass().getSimpleName()
      );
    }

    executor.execute(bot, method);
  }
}