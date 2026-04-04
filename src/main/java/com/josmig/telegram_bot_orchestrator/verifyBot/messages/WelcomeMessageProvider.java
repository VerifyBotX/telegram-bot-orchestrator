package com.josmig.telegram_bot_orchestrator.verifyBot.messages;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import java.io.Serializable;
import java.util.List;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class WelcomeMessageProvider {

  public List<PartialBotApiMethod<? extends Serializable>> welcomeMessage(Long chatId) {
    SendMessage welcome = TelegramMessageBuilder.forUser(String.valueOf(chatId))
      .withText("""
        👋¡Hola! Soy VerifyBot 📰🤖
        ¡Aquí para ayudarte a verificar noticias!
        """)
      .build();
    return List.of(welcome, buildMenuMessage(chatId));
  }

  private SendMessage buildMenuMessage(Long chatId) {
    return TelegramMessageBuilder.forUser(String.valueOf(chatId))
        .withText("🔎 Aquí tienes nuestras opciones:")
        .withReplyMarkup(MenuBuilder.mainMenu())
        .build();
  }
}