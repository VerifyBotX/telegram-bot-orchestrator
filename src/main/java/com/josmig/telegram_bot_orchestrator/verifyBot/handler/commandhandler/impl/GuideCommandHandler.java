package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.GUIDE_PREFIX;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.GUIDE_1;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.GUIDE_2;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.GUIDE_3;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.GUIDE_4;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.GUIDE_5;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.messages.GuideMessageProvider;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import java.io.Serializable;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Component
@RequiredArgsConstructor
public class GuideCommandHandler implements CommandHandler {

  private final GuideMessageProvider guideMessageProvider;

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(Long telegramId, String message) {
    if (message.startsWith(GUIDE_PREFIX)) {

      int guideNumber = Integer.parseInt(
        message.substring(GUIDE_PREFIX.length())
      );

      return guideMessageProvider.buildGuide(
        String.valueOf(telegramId),
        guideNumber
      );
    }
    throw new IllegalArgumentException(
      "Callback desconocido: " + message
    );
  }

  @Override
  public UserStateEnum operatedBotState() {
    return UserStateEnum.READING_GUIDE;
  }

  @Override
  public List<String> operatedCallBackQuery() {
    return List.of(
            GUIDE_1,
            GUIDE_2,
            GUIDE_3,
            GUIDE_4,
            GUIDE_5);
  }
}