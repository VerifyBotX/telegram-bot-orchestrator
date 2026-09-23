package com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.impl;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.VERIFY_NEWS;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import com.josmig.telegram_bot_orchestrator.verifyBot.messages.VerifyMessageBuilder;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.VerificationResultDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IUserService;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IVerificationService;
import com.josmig.telegram_bot_orchestrator.verifyBot.exception.NonPoliticalNewsException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

@Slf4j
@Component
@RequiredArgsConstructor
public class VerificationCommandHandler implements CommandHandler {

  private final IVerificationService verificationService;
  private final IUserService userService;
  private final VerifyMessageBuilder verifyMessageBuilder;

  @Override
  public List<PartialBotApiMethod<? extends Serializable>> handle(Long telegramId, String message) {
    try {
      if (VERIFY_NEWS.equals(message)) {
        userService.updateState(telegramId, UserStateEnum.VERIFYING_NEWS);
        return List.of(verifyMessageBuilder.buildVerifyMessage(telegramId));
      }

      List<PartialBotApiMethod<? extends Serializable>> messages = new ArrayList<>();
      messages.add(verifyMessageBuilder.verifyingTextMessage(telegramId));

      VerificationResultDTO result = verificationService.verifyText(message);
      userService.updateState(telegramId, UserStateEnum.START);
      messages.add(verifyMessageBuilder.buildResultMessage(telegramId, result));
      return messages;
    } catch (NonPoliticalNewsException ex) {
      log.info(
              "[VerificationHandler] Noticia no política para usuario {}",
              telegramId
      );

      userService.updateState(
              telegramId,
              UserStateEnum.START
      );

      return List.of(
              verifyMessageBuilder.buildNotPoliticalMessage(
                      telegramId,
                      ex.getMessage()
              )
      );

    } catch (IllegalArgumentException | IllegalStateException ex) {
      log.warn(
              "[VerificationHandler] No se pudo verificar noticia para usuario {}: {}",
              telegramId,
              ex.getMessage()
      );

      userService.updateState(
              telegramId,
              UserStateEnum.START
      );

      return List.of(
              verifyMessageBuilder.buildErrorMessage(
                      telegramId,
                      ex.getMessage()
              )
      );

    } catch (RuntimeException ex) {
      log.error(
              "[VerificationHandler] Error verificando noticia para usuario {}",
              telegramId,
              ex
      );

      userService.updateState(
              telegramId,
              UserStateEnum.START
      );

      return List.of(
              verifyMessageBuilder.buildErrorMessage(
                      telegramId,
                      "Intentalo nuevamente en unos minutos."
              )
      );
    }
  }

  @Override
  public UserStateEnum operatedBotState() {
    return UserStateEnum.VERIFYING_NEWS;
  }

  @Override
  public List<String> operatedCallBackQuery() {
    return List.of(VERIFY_NEWS);
  }
}
