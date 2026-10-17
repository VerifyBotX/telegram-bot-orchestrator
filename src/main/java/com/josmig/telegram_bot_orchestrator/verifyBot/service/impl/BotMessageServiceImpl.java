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
    try {
      var newsValidationResult = verificationService.verify(message);
      return buildMessage(chatId, buildMessage(newsValidationResult));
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
      .text("\uD83D\uDC4B ¡Hola! Soy VerifyBot \uD83E\uDD16\uD83D\uDCF0")
      .build();

    SendMessage instructions = SendMessage.builder()
      .chatId(chatId)
      .text("""
        \uD83D\uDD0E Estoy aquí para ayudarte a verificar la veracidad de noticias del ámbito político peruano \uD83C\uDDF5\uD83C\uDDEA\uD83C\uDFDB\uFE0F
        Envíame una noticia para verificarla.
        """)
      .build();

    return List.of(welcome, instructions);
  }

  private SendMessage buildMessage(Long chatId, String text) {
    return SendMessage.builder()
      .chatId(chatId)
      .text(text)
      .build();
  }

  private String buildMessage(boolean isValid) {
    String messageResultValidation = isValid
      ? "✅ La noticia parece verdadera.\n"
      : "\uD83D\uDEA8 La noticia parece ser FALSA.\n";

    return "\uD83E\uDD16 Resultado de la verificación\n"
      + messageResultValidation
      + "\uD83E\uDDE0 Este resultado fue obtenido mediante nuestro modelo de clasificación de noticias.\n"
      + "──────────────────────────\n"
      + "\uD83D\uDD04 ¿Quieres verificar otra noticia?\n"
      + "\uD83D\uDCF0 ¡Envíamela cuando quieras!";
  }
}