package com.josmig.telegram_bot_orchestrator.verifyBot.service;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.UserDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;

public interface IUserService {
  UserDTO findOrCreateUser(Long chatId);
  void updateState(Long telegramId, UserStateEnum newState);
}
