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
//public class HelpCommandHandler implements CommandHandler {
//
//    /*
//    Opcional, puedes hacerlo global (accesible desde cualquier estado).
//
//    Muestra una breve explicación de qué hace el bot.
//     */
//
//  @Override
//  public List<PartialBotApiMethod<? extends Serializable>> handle(User user, String message ) {
//    return List.of( );
//  }
//
//  @Override
//  public UserState operatedBotState( ) {
//    return UserState.GLOBAL;
//  }
//
//  @Override
//  public List<String> operatedCallBackQuery( ) {
//    return List.of( );
//  }
//}