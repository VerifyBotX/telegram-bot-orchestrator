package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserState;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

import java.io.Serializable;
import java.util.List;

public interface CommandHandler {

  List<PartialBotApiMethod<? extends Serializable>> handle(String chatId, String message );

  UserState operatedBotState( );

  List<String> operatedCallBackQuery( );
}