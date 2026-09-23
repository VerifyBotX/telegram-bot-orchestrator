package com.josmig.telegram_bot_orchestrator.verifyBot.messages;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.Emotions;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpProcessorResDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.VerificationResultDTO;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class VerifyMessageBuilder {

  public SendMessage buildVerifyMessage(Long telegramId) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("""
        Enviame la noticia del ámbito político peruano que desees verificar.

        Puedes mandar texto, una imagen o un audio con la noticia.
        """)
      .build();
  }

  public SendMessage verifyingTextMessage(Long telegramId) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("🔍 Verificando la noticia...")
      .build();
  }

  public SendMessage extractingTextMessage(Long telegramId) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("🔎 Extrayendo texto del archivo recibido...")
      .build();
  }

  public SendMessage buildResultMessage(Long telegramId, VerificationResultDTO verification) {
    NlpProcessorResDTO result = verification.nlpResponse().getResult();

    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("""
        %s Resultado: %s

        Texto analizado:
        %s

        Modelos:
        Naive Bayes: %s
        SVM: %s
        Random Forest: %s

        Emociones detectadas:
        %s
        """
        .formatted(
          verification.realNews() ? "✅" : "❌",
          verification.realNews() ? "La noticia parece VERDADERA" : "La noticia parece FALSA",
          truncate(verification.analyzedText()),
          result.getNaiveBayes(),
          result.getSVM(),
          result.getRandomForest(),
          formatEmotions(result.getEmotions())
        ))
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();
  }

  public SendMessage buildErrorMessage(Long telegramId, String detail) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("No pude verificar la noticia por ahora. " + detail)
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();
  }

  public SendMessage buildNotPoliticalMessage(Long telegramId, String detail) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
            .withText("🚫 *NOTICIA NO VÁLIDA PARA VERIFICACIÓN*\n\n" + detail)
            .withReplyMarkup(MenuBuilder.backToMainMenuButton())
            .build();
  }

  public SendMessage buildUnsupportedMediaMessage(Long telegramId) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("Para verificar imagenes o audios, primero elige la opcion Verificar noticia.")
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();
  }

  private String formatEmotions(Emotions emotions) {
    if (emotions == null || emotions.getProbabilities() == null) {
      return "No disponibles";
    }

    Emotions.Probabilities probabilities = emotions.getProbabilities();
    return """
      🙂 Joy: %s
      😔 Sadness: %s
      😠 Anger: %s
      😮 Surprise: %s
      🤢 Disgust: %s
      😨 Fear: %s
      🧭 Others: %s
      Principal: %s
      """
      .formatted(
        percent(probabilities.getJoy()),
        percent(probabilities.getSadness()),
        percent(probabilities.getAnger()),
        percent(probabilities.getSurprise()),
        percent(probabilities.getDisgust()),
        percent(probabilities.getFear()),
        percent(probabilities.getOthers()),
        emotions.getPrincipal()
      );
  }

  private String percent(BigDecimal value) {
    if (value == null) {
      return "N/A";
    }
    return value
      .multiply(BigDecimal.valueOf(100))
      .setScale(2, RoundingMode.HALF_UP)
      .stripTrailingZeros()
      .toPlainString() + "%";
  }

  private String truncate(String text) {
    if (text == null || text.length() <= 700) {
      return text;
    }
    return text.substring(0, 700) + "...";
  }
}
