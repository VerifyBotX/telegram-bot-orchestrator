package com.josmig.telegram_bot_orchestrator.verifyBot.handler.updatehandler;

import java.io.Serializable;
import java.util.List;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.ProcessedUpdate;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

public interface UpdateHandler {

  boolean supports(ProcessedUpdate update);

  List<PartialBotApiMethod<? extends Serializable>> handle(ProcessedUpdate update);
}