package com.josmig.telegram_bot_orchestrator.verifyBot.messages;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.QuizQuestionDTO;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
@RequiredArgsConstructor
public class QuizMessageBuilder {

  public List<SendMessage> buildIntroMessages(Long telegramId, QuizQuestionDTO firstQuestion) {
    SendMessage intro = TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("Que tan bueno eres detectando noticias falsas?")
      .build();

    SendMessage instructions = TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("Responde si cada noticia es real o falsa. Vamos!")
      .build();

    return List.of(intro, instructions, buildQuestionMessage(telegramId, firstQuestion));
  }

  public SendMessage buildQuestionMessage(Long telegramId, QuizQuestionDTO question) {
    String text = String.format(
      """
      Pregunta %d de %d

      %s

      %s
      """,
      question.questionNumber(),
      question.totalQuestions(),
      question.title(),
      question.content()
    );

    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText(text)
      .withReplyMarkup(MenuBuilder.quizAnswerOptions(question.newsId()))
      .build();
  }

  public SendMessage buildAnswerFeedback(Long telegramId, boolean answerCorrect) {
    String text = answerCorrect
      ? "Correcto. Buen ojo."
      : "Incorrecto. Esta se escapo.";

    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText(text)
      .build();
  }

  public SendMessage buildFinishedMessage(Long telegramId, int scoreCorrect, int totalQuestions) {
    int percentage = totalQuestions == 0 ? 0 : scoreCorrect * 100 / totalQuestions;

    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText(String.format(
        """
        Has terminado el cuestionario.
        Puntaje: %d/%d (%d%%)
        """,
        scoreCorrect,
        totalQuestions,
        percentage
      ))
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();
  }

  public SendMessage buildErrorMessage(Long telegramId, String reason) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("No pude procesar el cuestionario ahora. " + reason)
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();
  }
}
