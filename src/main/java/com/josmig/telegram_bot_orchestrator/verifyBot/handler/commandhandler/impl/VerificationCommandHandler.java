//package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;
//
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.josmig.telegram_bot_orchestrator.verifyBot.builder.MenuBuilder;
//import com.josmig.telegram_bot_orchestrator.verifyBot.builder.TelegramMessageBuilder;
//import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpProcessorReqDTO;
//import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpWrapperDTO;
//import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserState;
//import lombok.RequiredArgsConstructor;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//import org.springframework.stereotype.Component;
//import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
//import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
//
//import java.io.Serializable;
//import java.text.DecimalFormat;
//import java.util.List;
//
//@Component
//@RequiredArgsConstructor
//public class VerificationCommandHandler implements CommandHandler {
//
//  private static final Logger logger = LogManager.getLogger(VerificationCommandHandler.class);
//
//  private final NlpProcessorClient client;
//  private final IUserRepository userRepository;
//  private final VerifyMessageBuilder verifyMessageBuilder;
//  private final Gson gson;
//
//    /*
//    Responde al estado VERIFYING_NEWS.
//
//    Recoge el texto, imagen o video de la noticia.
//
//    Inicia el proceso de verificación (puedes hacerlo asincrónico si quieres).
//
//    Luego cambia el estado a NEWS_VERIFICATION_COMPLETED y muestra resultado.
//     */
//
//  @Override
//  public List<PartialBotApiMethod<? extends Serializable>> handle(User user, String message) {
//    logger.info("[VerificationHandler] Usuario {} está verificando una noticia", user.getChatId());
//    logger.debug("[VerificationHandler] Mensaje recibido: {}", message);
//
//    DecimalFormat df = new DecimalFormat("0.################"); // dinámico hasta 16+
//
//    if (!UserState.VERIFYING_NEWS.equals(user.getBotStateEnum())) {
//      logger.info("[VerificationHandler] Usuario {} está verificando una noticia", user.getChatId());
//      user.setBotStateEnum(UserState.VERIFYING_NEWS);
//      userRepository.save(user);
//      return List.of(verifyMessageBuilder.buildVerifyMessage(user));
//    }
//
//    //SendMessage verifyMessage = verifyMessageBuilder.verifyingMessage(user, message);
//
//    NlpProcessorReqDTO nlpProcessorRequest = new NlpProcessorReqDTO(message);
//
//    // TODO: MEJORAR
//    try {
//      logger.info("[VerifyNews] Payload JSON: {}", new ObjectMapper().writeValueAsString(nlpProcessorRequest));
//    } catch (JsonProcessingException e) {
//      throw new RuntimeException(e);
//    }
//
//    NlpWrapperDTO nlpResponse = client.verifyNews(nlpProcessorRequest);
//
//    logger.info("========================================");
//    logger.info("[VerificationHandler] Respuesta del procesador NLP: {}", gson.toJson(nlpResponse.getResultado()));
//
//    //if ("VERDADERA".equals(nlpProcessorResponse.getResultado())) {
//    //    logger.info("[VerificationHandler] La noticia es VERDADERA");
//    //    user.setBotStateEnum(StateEnum.NEWS_VERIFICATION_COMPLETED);
//    //    userRepository.save(user);
//    //    return List.of(verifyMessage, verifyMessageBuilder.showResult(user, "VERIFICATION_RESULT_TRUE"));
//    //} else {
//    //    logger.info("[VerificationHandler] La noticia es FALSA");
//    //    user.setBotStateEnum(StateEnum.NEWS_VERIFICATION_COMPLETED);
//    //    userRepository.save(user);
//    //    return List.of(verifyMessage, verifyMessageBuilder.showResult(user, "VERIFICATION_RESULT_FALSE"));
//    //}
//
//    String responseAlgorithms = String.format(
//      "Naive Bayes: %s\nSVM: %s\nRandom Forest: %s",
//      nlpResponse.getResultado().getNaiveBayes(),
//      nlpResponse.getResultado().getSVM(),
//      nlpResponse.getResultado().getRandomForest()
//    );
//
//    String responseEmotions = String.format(
//      "Emociones: \nJoy: %s\nSadness: %s\nAnger: %s\nSurprise: %s\nDisgust: %s\nFear: %s",
//      nlpResponse.getResultado().getEmociones().getProbas() != null ?
//        df.format(nlpResponse.getResultado().getEmociones().getProbas().getJoy()) : "N/A",
//      nlpResponse.getResultado().getEmociones().getProbas() != null ?
//        df.format(nlpResponse.getResultado().getEmociones().getProbas().getSadness()) : "N/A",
//      nlpResponse.getResultado().getEmociones().getProbas() != null ?
//        df.format(nlpResponse.getResultado().getEmociones().getProbas().getAnger()) : "N/A",
//      nlpResponse.getResultado().getEmociones().getProbas() != null ?
//        df.format(nlpResponse.getResultado().getEmociones().getProbas().getSurprise()) : "N/A",
//      nlpResponse.getResultado().getEmociones().getProbas() != null ?
//        df.format(nlpResponse.getResultado().getEmociones().getProbas().getDisgust()) : "N/A",
//      nlpResponse.getResultado().getEmociones().getProbas() != null ?
//        df.format(nlpResponse.getResultado().getEmociones().getProbas().getFear()) : "N/A"
//    );
//
//    SendMessage algorithmMessages = TelegramMessageBuilder.forUser(user)
//      .withText(responseAlgorithms)
//      .build();
//
//    SendMessage emotionMessage = TelegramMessageBuilder.forUser(user)
//      .withText(responseEmotions)
//      .build();
//
//    SendMessage returnMessage = TelegramMessageBuilder.forUser(user)
//      .withText("🎉 ¡Has terminado de verificar tu noticia!.")
//      .withReplyMarkup(MenuBuilder.backToMainMenuButton())
//      .build();
//
//    return List.of(algorithmMessages, emotionMessage, returnMessage);
//  }
//
//  @Override
//  public UserState operatedBotState() {
//    return UserState.VERIFYING_NEWS;
//  }
//
//  @Override
//  public List<String> operatedCallBackQuery() {
//    return List.of(
//      VERIFY_NEWS,
//      START_VERIFICATION,
//      CANCEL_VERIFICATION,
//      VERIFYING_NEWS,
//      VERIFICATION_RESULT_TRUE,
//      VERIFICATION_RESULT_FALSE
//    );
//  }
//}