//package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;
//
//import org.springframework.stereotype.Component;
//import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
//
//import java.io.Serializable;
//import java.util.List;
//
//@Component
//public class FeedbackCommandHandler implements CommandHandler {
//
//    /*
//    Responde al estado FEEDBACK_SURVEY.
//
//    Realiza preguntas de satisfacción una por una.
//
//    Guarda las respuestas.
//
//    Al finalizar, vuelve a START.
//     */
//
//  @Override
//  public List<PartialBotApiMethod<? extends Serializable>> handle(User user, String message ) {
//    return List.of( );
//  }
//
//  @Override
//  public StateEnum operatedBotState( ) {
//    return StateEnum.FEEDBACK_SURVEY;
//  }
//
//  @Override
//  public List<String> operatedCallBackQuery( ) {
//    return List.of( );
//  }
//}