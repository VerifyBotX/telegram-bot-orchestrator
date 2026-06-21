package com.josmig.telegram_bot_orchestrator.verifyBot.model.records;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;

public record UserDTO(
  String firstName,
  String username,
  Long telegramId,
  UserStateEnum currentState
) {}