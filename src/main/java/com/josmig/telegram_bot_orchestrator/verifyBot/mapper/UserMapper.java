package com.josmig.telegram_bot_orchestrator.verifyBot.mapper;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.UserDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

  public UserDTO toDTO(User user) {
    return new UserDTO(
      user.getFirstName(),
      user.getUsername(),
      user.getTelegramId(),
      user.getUserState().getCurrentState()
    );
  }
}
