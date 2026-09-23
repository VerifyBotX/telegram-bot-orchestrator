package com.josmig.telegram_bot_orchestrator.verifyBot.messages;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import java.io.Serializable;
import java.util.List;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.UserDTO;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class WelcomeMessageProvider {

  public List<PartialBotApiMethod<? extends Serializable>> backToMenu(Long telegramId) {
    return List.of(buildMenuMessage(telegramId));
  }

  public List<PartialBotApiMethod<? extends Serializable>> welcomeMessage(Long telegramId) {
    SendMessage welcome = TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("""
        👋¡Hola! Soy VerifyBot 📰🤖
        ¡Estoy aquí para ayudarte a verificar la veracidad de noticias del ámbito político peruano!
        """)
      .build();
    return List.of(welcome, buildMenuMessage(telegramId));
  }

  private SendMessage buildMenuMessage(Long telegramId) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
        .withText("🔎 Aquí tienes nuestras opciones:")
        .withReplyMarkup(MenuBuilder.mainMenu())
        .build();
  }
}