package com.josmig.telegram_bot_orchestrator.verifyBot.handler;

import com.josmig.telegram_bot_orchestrator.verifyBot.service.BotMessageService;
import java.util.Collections;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Slf4j
@Service
@RequiredArgsConstructor
public class TelegramBotHandler {

  private final BotMessageService botMessageService;

  public List<PartialBotApiMethod<?>> processMessage(Update update) {
    if (!update.hasMessage()) {
      return null;
    }

    var telegramMessage = update.getMessage();
    var chatId = telegramMessage.getChatId();

    if (!telegramMessage.hasText()) {
      return Collections.singletonList(SendMessage.builder()
        .chatId(chatId)
        .text("VerifyBot solo admite noticias en formato de texto.")
        .build());
    }

    var message = update.getMessage().getText();

    return message.equals("/start")
      ? botMessageService.sendWelcomeMessage(chatId.toString())
      : Collections.singletonList(botMessageService.processMessage(chatId, message));

  }
}