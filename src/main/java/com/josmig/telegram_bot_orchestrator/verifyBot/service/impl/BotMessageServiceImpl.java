package com.josmig.telegram_bot_orchestrator.verifyBot.service.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.exception.NewsVerificationException;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.BotMessageService;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.NewsVerificationService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Slf4j
@RequiredArgsConstructor
@Service
public class BotMessageServiceImpl implements BotMessageService {

  private final NewsVerificationService verificationService;

  @Override
  public SendMessage processMessage(Long chatId, String message) {
    if (message == null || message.isBlank()) {
      return buildMessage(
        chatId,
        "Ingresa una noticia con texto para verificar."
      );
    }

    try {
      var verificationResult = verificationService.verify(message);

      String response = switch (verificationResult) {
        case REAL -> "✅ La noticia parece verdadera.";
        case FAKE -> "❌ La noticia parece falsa.";
      };

      return buildMessage(chatId, response);
    } catch (NewsVerificationException e) {
      log.error("Error al verificar la noticia para el chatId: {}", chatId, e);

      return buildMessage(
        chatId,
        "⚠️ Ups, se produjo un error al intentar verificar la noticia. Inténtalo nuevamente más tarde."
      );
    }
  }

  @Override
  public List<PartialBotApiMethod<?>> sendWelcomeMessage(String chatId) {
    SendMessage welcome = SendMessage.builder()
      .chatId(chatId)
      .text("¡Bienvenido a VerifyBot! 📰🤖")
      .build();

    SendMessage instructions = SendMessage.builder()
      .chatId(chatId)
      .text("Envíame una noticia para verificarla.")
      .build();

    return List.of(welcome, instructions);
  }

  private SendMessage buildMessage(Long chatId, String text) {
    return SendMessage.builder()
      .chatId(chatId)
      .text(text)
      .build();
  }
}