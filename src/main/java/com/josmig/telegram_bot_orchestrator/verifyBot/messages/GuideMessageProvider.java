package com.josmig.telegram_bot_orchestrator.verifyBot.messages;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_1_CONTENT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_1_SOURCES;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_2_CONTENT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_2_SOURCES;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_3_CONTENT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_3_SOURCES;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_4_CONTENT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_4_SOURCES;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_5_CONTENT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideImages.GUIDE_5_SOURCES;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.FINAL_MESSAGE_GUIDE;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.GuideTexts.GUIDE_1_INTRO;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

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
      case 5 -> buildGuide5(telegramId);
      default -> throw new IllegalArgumentException();
    };
  }

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide1(
          String telegramId) {

    SendMessage descriptionGuide =
            TelegramMessageBuilder.forChatId(telegramId)
                    .withText(GUIDE_1_INTRO)
                    .build();

    SendPhoto guide =
            buildPhoto(
                    telegramId,
                    GUIDE_1_CONTENT,
                    null
            );

    SendPhoto sources =
            buildPhoto(
                    telegramId,
                    GUIDE_1_SOURCES,
                    MenuBuilder.guide(2)
            );

    return List.of(
            descriptionGuide,
            guide,
            sources
    );
  }

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide2(
          String telegramId) {

    SendPhoto guide =
            buildPhoto(
                    telegramId,
                    GUIDE_2_CONTENT,
                    null
            );

    SendPhoto sources =
            buildPhoto(
                    telegramId,
                    GUIDE_2_SOURCES,
                    MenuBuilder.guide(3)
            );

    return List.of(
            guide,
            sources
    );
  }

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide3(
          String telegramId) {

    SendPhoto guide =
            buildPhoto(
                    telegramId,
                    GUIDE_3_CONTENT,
                    null
            );

    SendPhoto sources =
            buildPhoto(
                    telegramId,
                    GUIDE_3_SOURCES,
                    MenuBuilder.guide(4)
            );

    return List.of(
            guide,
            sources
    );
  }

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide4(
          String telegramId) {

    SendPhoto guide =
            buildPhoto(
                    telegramId,
                    GUIDE_4_CONTENT,
                    null
            );

    SendPhoto sources =
            buildPhoto(
                    telegramId,
                    GUIDE_4_SOURCES,
                    MenuBuilder.guide(5)
            );

    return List.of(
            guide,
            sources
    );
  }

  public List<PartialBotApiMethod<? extends Serializable>> buildGuide5(
          String telegramId) {

    SendPhoto guide =
            buildPhoto(
                    telegramId,
                    GUIDE_5_CONTENT,
                    null
            );

    SendPhoto sources =
            buildPhoto(
                    telegramId,
                    GUIDE_5_SOURCES,
                    null
            );

    SendMessage returnMessage =
            TelegramMessageBuilder.forChatId(telegramId)
                    .withText(FINAL_MESSAGE_GUIDE)
                    .withReplyMarkup(
                            MenuBuilder.backToMainMenuButton()
                    )
                    .build();

    return List.of(
            guide,
            sources,
            returnMessage
    );
  }

  private SendPhoto buildPhoto(
          String telegramId,
          String imagePath,
          InlineKeyboardMarkup replyMarkup) {

    try {
      ClassPathResource resource =
              new ClassPathResource(imagePath);

      if (!resource.exists()) {
        throw new IllegalStateException(
                "No existe la imagen de la guía: " + imagePath
        );
      }

      InputFile inputFile =
              new InputFile(
                      resource.getInputStream(),
                      resource.getFilename()
              );

      SendPhoto sendPhoto = new SendPhoto();
      sendPhoto.setChatId(telegramId);
      sendPhoto.setPhoto(inputFile);

      if (replyMarkup != null) {
        sendPhoto.setReplyMarkup(replyMarkup);
      }

      return sendPhoto;

    } catch (IOException exception) {
      throw new IllegalStateException(
              "No se pudo cargar la imagen de la guía: "
                      + imagePath,
              exception
      );
    }
  }
}