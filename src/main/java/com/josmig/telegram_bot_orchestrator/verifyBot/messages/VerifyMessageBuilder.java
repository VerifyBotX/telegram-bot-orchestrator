package com.josmig.telegram_bot_orchestrator.verifyBot.messages;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class VerifyMessageBuilder {

  //public SendMessage buildVerifyMessage(User user) {
  //  return TelegramMessageBuilder.forUser(user)
  //    .withText("Ingrese noticia a verificar:")
  //    .build();
  //}
//
  //public SendMessage verifyingMessage(User user, String news) {
  //  return TelegramMessageBuilder.forUser(user)
  //    .withText("🔍 Verificando: " + news)
  //    .build();
  //}
//
  //public SendMessage showResult(User user, String callback) {
  //  SendMessage responseMessage;
  //  if (VERIFICATION_RESULT_TRUE.equals(callback)) {
  //    responseMessage = TelegramMessageBuilder.forUser(user)
  //      .withText("✅ La noticia es verdadera")
  //      .build();
  //  } else {
  //    responseMessage = TelegramMessageBuilder.forUser(user)
  //      .withText("❌ La noticia es falsa")
  //      .build();
  //  }
  //  return responseMessage;
  //}
}