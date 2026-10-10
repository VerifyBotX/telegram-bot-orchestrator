package com.josmig.telegram_bot_orchestrator.verifyBot.service;

import java.util.List;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

public interface BotMessageService {

  SendMessage processMessage(Long chatId, String message);

  List<PartialBotApiMethod<?>> sendWelcomeMessage(String chatId);
}