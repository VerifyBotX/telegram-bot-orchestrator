package com.josmig.telegram_bot_orchestrator.verifyBot.resolver;

import com.josmig.telegram_bot_orchestrator.verifyBot.service.BotMessageService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

@Slf4j
@Component
@RequiredArgsConstructor
public class MessageResolver {

  private final BotMessageService botMessageService;

  public List<PartialBotApiMethod<?>> resolveMessage(
          Long chatId,
          String message) {

    log.info(
            "[MessageResolver] Procesando mensaje para chatId: {}",
            chatId
    );

    if ("/start".equals(message.trim())) {
      return botMessageService.sendWelcomeMessage(
              chatId.toString()
      );
    }

    SendMessage response = botMessageService.processMessage(
            chatId,
            message
    );

    return List.of(response);
  }
}