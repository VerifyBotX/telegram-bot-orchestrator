package com.josmig.telegram_bot_orchestrator.verifyBot.messages;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.QuizQuestionDTO;
import java.util.List;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Component
public class QuizMessageBuilder {

  public List<SendMessage> buildIntroMessages(Long telegramId, QuizQuestionDTO firstQuestion) {
    SendMessage intro = TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("¿Qué tan bueno eres detectando noticias falsas?")
      .build();

    SendMessage instructions = TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText(
        "Te mostraré " + firstQuestion.totalQuestions()
          + " noticias. Indica si cada una es verdadera o falsa."
      )
      .build();

    return List.of(intro, instructions, buildQuestionMessage(telegramId, firstQuestion));
  }

  public SendMessage buildQuestionMessage(Long telegramId, QuizQuestionDTO question) {
    String questionText = """
      Pregunta %d de %d

      %s

      %s
      """.formatted(
      question.questionNumber(),
      question.totalQuestions(),
      escapeMarkdown(question.title()),
      escapeMarkdown(question.content())
    );

    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText(questionText)
      .withReplyMarkup(MenuBuilder.quizAnswer(question.newsId()))
      .build();
  }

  public SendMessage buildAnswerFeedback(Long telegramId, boolean correct) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText(correct ? "Respuesta correcta." : "Respuesta incorrecta.")
      .build();
  }

  public SendMessage buildFinishedMessage(
    Long telegramId,
    int scoreCorrect,
    int totalQuestions
  ) {
    int percentage = totalQuestions == 0 ? 0 : scoreCorrect * 100 / totalQuestions;
    String result = percentage >= 50 ? "Buen trabajo." : "Sigue practicando.";

    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("""
        Has terminado el cuestionario.
        Resultado: %d de %d respuestas correctas (%d%%).
        %s
        """.formatted(scoreCorrect, totalQuestions, percentage, result))
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();
  }

  public SendMessage buildErrorMessage(Long telegramId, String detail) {
    return TelegramMessageBuilder.forUser(String.valueOf(telegramId))
      .withText("No pude continuar el cuestionario. " + escapeMarkdown(detail))
      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
      .build();
  }

  private String escapeMarkdown(String text) {
    if (text == null) {
      return "";
    }
    return text
      .replace("\\", "\\\\")
      .replace("_", "\\_")
      .replace("*", "\\*")
      .replace("[", "\\[")
      .replace("`", "\\`");
  }
}
