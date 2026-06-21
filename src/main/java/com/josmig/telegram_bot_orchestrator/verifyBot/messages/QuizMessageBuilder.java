package com.josmig.telegram_bot_orchestrator.verifyBot.messages;

import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

import java.util.List;

@Component
@RequiredArgsConstructor
public class QuizMessageBuilder {

  //public SendMessage buildQuestionMessage(User user, String questionText, int questionNumber) {
  //  return TelegramMessageBuilder.forUser(user)
  //    .withText(questionText)
  //    .withReplyMarkup(MenuBuilder.menuOneQuiz(questionNumber))
  //    .build();
  //}
//
  public List<SendMessage> buildIntroMessages(String telegramId, SendMessage firstQuestion) {
    SendMessage intro = TelegramMessageBuilder.forUser(telegramId)
      .withText("📢 ¿Qué tan bueno eres detectando Noticias Falsas? 🎭")
      .build();

    SendMessage instructions = TelegramMessageBuilder.forUser(telegramId)
      .withText("📌 Te haré 5 preguntas con opciones. ¡Vamos! 🚀")
      .build();
    return List.of(intro, instructions, firstQuestion);
  }

  //public SendMessage buildFinishedMessage(User user) {
  //  int percentage = user.getScore() * 100 / 5;
  //  String emoji = percentage >= 50 ? "😊" : "😢";
//
  //  return TelegramMessageBuilder.forUser(user)
  //    .withText(String.format("""
  //                      🎉 ¡Has terminado el cuestionario!
  //                      Tu puntuación es: %s%% %s
  //                      Gracias por participar. 👏
  //                      """, percentage, emoji))
  //    .withReplyMarkup(MenuBuilder.backToMainMenuButton())
  //    .build();
  //}
//
  //public List<SendMessage> buildNameSettingsMenuMessage(User user) {
  //  SendMessage intro = TelegramMessageBuilder.forUser(user)
  //    .withText("🛠 Estás en el menú de configuración.")
  //    .build();
//
  //  SendMessage instruction = TelegramMessageBuilder.forUser(user)
  //    .withText("🔤 Puedes actualizar tu nombre para que no aparezca como tu ID.")
  //    .build();
//
  //  SendMessage question = TelegramMessageBuilder.forUser(user)
  //    .withText("👇 ¿Qué deseas hacer?")
  //    .withReplyMarkup(MenuBuilder.buildChangeNameMenu())
  //    .build();
//
  //  return List.of(intro, instruction, question);
  //}
//
  //public List<SendMessage> buildRequestNameInputMessages(User user) {
  //  SendMessage intro = TelegramMessageBuilder.forUser(user)
  //    .withText("📝 Por favor, envíame tu nuevo nombre.")
  //    .build();
//
  //  SendMessage nameExample = TelegramMessageBuilder.forUser(user)
  //    .withText("(Ejemplo: Juan Pérez)")
  //    .build();
//
  //  return List.of(intro, nameExample);
  //}
//
  //public List<SendMessage> buildNameUpdatedConfirmation(User user, String newName) {
  //  SendMessage intro = TelegramMessageBuilder.forUser(user)
  //    .withText("✅ ¡Perfecto! Tu nombre ha sido actualizado a " + newName)
  //    .build();
//
  //  SendMessage nameExample = TelegramMessageBuilder.forUser(user)
  //    .withText("👤 Ahora aparecerás con este nombre en futuras interacciones.")
  //    .withReplyMarkup(MenuBuilder.backToMainMenuButton())
  //    .build();
//
  //  return List.of(intro, nameExample);
  //}
//
  //public List<SendMessage> buildNameChangeCancelledMessage(User user) {
  //  SendMessage cancelled = TelegramMessageBuilder.forUser(user)
  //    .withText("❌ No se realizó ningún cambio de nombre.")
  //    .build();
//
  //  SendMessage back = TelegramMessageBuilder.forUser(user)
  //    .withText("🔙 Has vuelto al menú principal.")
  //    .withReplyMarkup(MenuBuilder.backToMainMenuButton())
  //    .build();
//
  //  return List.of(cancelled, back);
  //}
}