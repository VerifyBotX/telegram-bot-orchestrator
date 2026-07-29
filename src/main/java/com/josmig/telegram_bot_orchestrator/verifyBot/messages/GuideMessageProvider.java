package com.josmig.telegram_bot_orchestrator.verifyBot.messages;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.FINAL_MESSAGE_GUIDE;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_1_CONTENT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_1_INTRO;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_1_SOURCES;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_2_CONTENT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_2_SOURCES;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_3_CONTENT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_3_SOURCES;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_4_CONTENT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_4_SOURCES;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import java.io.Serializable;
import java.util.List;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class GuideMessageProvider {

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide(
    String telegramId,
    int guideNumber) {

    return switch (guideNumber) {
      case 1 -> buildGuide1(telegramId);
      case 2 -> buildGuide2(telegramId);
      case 3 -> buildGuide3(telegramId);
      case 4 -> buildGuide4(telegramId);
      default -> throw new IllegalArgumentException();
    };
  }

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide1(String telegramId) {

    SendMessage descriptionGuide = TelegramMessageBuilder.forChatId(telegramId)
      .withText(GUIDE_1_INTRO)
      .build();

    SendMessage guide = TelegramMessageBuilder.forUser(telegramId)
      .withText(GUIDE_1_CONTENT)
      .build();

    SendMessage sources = TelegramMessageBuilder.forUser(telegramId)
      .withText(GUIDE_1_SOURCES)
      .withReplyMarkup(MenuBuilder.guide(2))
      .build();

    return List.of(descriptionGuide, guide, sources);
  }

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide2(String telegramId) {
    SendMessage guide = TelegramMessageBuilder.forChatId(telegramId)
      .withText(GUIDE_2_CONTENT)
      .build();

    SendMessage titles = TelegramMessageBuilder.forChatId(telegramId)
      .withText(GUIDE_2_SOURCES)
      .withReplyMarkup(MenuBuilder.guide(3))
      .build();

    return List.of(guide, titles);
  }

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide3(String telegramId) {
    SendMessage guide = TelegramMessageBuilder.forChatId(telegramId)
      .withText(GUIDE_3_CONTENT)
      .build();

    SendMessage redirectionGoogle = TelegramMessageBuilder.forChatId(telegramId)
      .withText(GUIDE_3_SOURCES)
      .withReplyMarkup(MenuBuilder.guide(4))
      .build();

    return List.of(guide, redirectionGoogle);
  }

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide4(String telegramId) {
    SendMessage guide = TelegramMessageBuilder.forChatId(telegramId)
      .withText(GUIDE_4_CONTENT)
      .build();

    SendMessage examplesText = TelegramMessageBuilder.forChatId(telegramId)
      .withText(GUIDE_4_SOURCES)
      .build();

    SendMessage returnMessage = TelegramMessageBuilder.forChatId(telegramId)
      .withText(FINAL_MESSAGE_GUIDE)
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();

    return List.of(guide, examplesText, returnMessage);
  }
}