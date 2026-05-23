//package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;
//
//import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
//import lombok.RequiredArgsConstructor;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Component;
//import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
//import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
//
//import java.io.Serializable;
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Map;
//
//@Component
//@RequiredArgsConstructor
//public class SurveyCommandHandler implements CommandHandler {
//
//  private static final Logger log = LoggerFactory.getLogger(SurveyCommandHandler.class);
//
//  private final SurveySessionService sessionService;
//  private final ISurveyAnswerRepository answerRepository;
//
//  private static final Map<Integer, String> QUESTIONS = Map.of(
//    1, "1. ¿Cómo estuvo tu experiencia con VerifyBot hoy? 🌟",
//    2, "2. ¿Qué tan satisfecho estás con el tiempo que te toma verificar una noticia con VerifyBot? ⏱️",
//    3, "3. ¿Qué tan satisfecho estás con la idea de recomendar VerifyBot a otros?🧑‍🤝‍🧑",
//    4, "4. ¿Qué tan satisfecho estás con la precisión de los resultados de verificación de VerifyBot?💌",
//    5, "5. En cuanto a la probabilidad de seguir usando VerifyBot en el futuro, ¿qué tan satisfecho estás?🧠",
//    6, "6. ¿La información que te proporcionó el bot fue clara y fácil de entender?🧾"
//  );
//
//  @Override
//  public List<PartialBotApiMethod<? extends Serializable>> handle(User user, String message) {
//    Long userId = user.getChatId();
//    SurveySessionService.SurveySession session = sessionService.getSession(userId);
//
//    if (SURVEY.equals(message)) {
//      sessionService.clearSession(userId);
//      session = sessionService.getSession(userId);
//      String questionText = QUESTIONS.get(session.getCurrentQuestion());
//      SendMessage firstQuestion = TelegramMessageBuilder.forUser(user)
//        .withText(questionText)
//        .withReplyMarkup(MenuBuilder.likertScale())
//        .build();
//      return List.of(firstQuestion);
//    }
//
//    // Si es una respuesta válida
//    if (operatedCallBackQuery().contains(message)) {
//      session.recordAnswer(message);
//      session.nextQuestion();
//    }
//
//    if (session.isFinished()) {
//      log.info("Respuestas del usuario {}: {}", userId, session.getResponses());
//
//      session.getResponses().forEach((questionNumber, answer) -> {
//        SurveyAnswers entity = SurveyAnswers.builder()
//          .user(user)
//          .questionNumber(questionNumber)
//          .satisfactionLevel(answer)
//          .answerAt(LocalDateTime.now())
//          .build();
//
//        answerRepository.save(entity);
//      });
//
//      SendMessage endMessage = TelegramMessageBuilder.forUser(user)
//        .withText("✅ ¡Gracias por completar la encuesta!")
//        .withReplyMarkup(MenuBuilder.backToMainMenuButton())
//        .build();
//
//      sessionService.clearSession(userId);
//      return List.of(endMessage);
//    }
//
//    String questionText = QUESTIONS.get(session.getCurrentQuestion());
//    SendMessage nextQuestion = TelegramMessageBuilder.forUser(user)
//      .withText(questionText)
//      .withReplyMarkup(MenuBuilder.likertScale())
//      .build();
//
//    return List.of(nextQuestion);
//  }
//
//  @Override
//  public StateEnum operatedBotState() {
//    return FEEDBACK_SURVEY;
//  }
//
//  @Override
//  public List<String> operatedCallBackQuery() {
//    return List.of(SURVEY, VERY_SATISFIED, SATISFIED, NEUTRAL, UNSATISFIED);
//  }
//}