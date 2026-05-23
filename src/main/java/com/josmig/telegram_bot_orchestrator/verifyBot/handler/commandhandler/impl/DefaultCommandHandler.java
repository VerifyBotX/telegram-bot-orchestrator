//package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;
//
//import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
//import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserState;
//import org.springframework.stereotype.Component;
//import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
//
//import java.io.Serializable;
//import java.util.List;
//
//@Component
//public class DefaultCommandHandler implements CommandHandler {
//
//    /*
//    Maneja mensajes inesperados o estados sin flujo asignado.
//
//    Responde con algo tipo: "No entendí tu mensaje, por favor selecciona una opción del menú."
//
//    Opcional: Redirige al StartHandler.
//     */
//
//  @Override
//  public List<PartialBotApiMethod<? extends Serializable>> handle(User user, String message ) {
//    return List.of( );
//  }
//
//  @Override
//  public UserState operatedBotState( ) {
//    return null;
//  }
//
//  @Override
//  public List<String> operatedCallBackQuery( ) {
//    return List.of( );
//  }
//}
