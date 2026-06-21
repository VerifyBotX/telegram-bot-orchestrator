package com.josmig.telegram_bot_orchestrator.verifyBot.service.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.mapper.UserMapper;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.UserDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.User;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import com.josmig.telegram_bot_orchestrator.verifyBot.repository.IUserRepository;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

  private final Logger logger = LoggerFactory.getLogger(this.getClass());
  private final IUserRepository userRepository;
  private final UserMapper userMapper;

  @Override
  public UserDTO findOrCreateUser(Long telegramId) {
    return userMapper.toDTO(
      findOrCreateEntity(telegramId)
    );
  }

  public void updateState(Long telegramId, UserStateEnum newState) {
    User user = findOrCreateEntity(telegramId);
    user.getUserState().setCurrentState(newState);
    userRepository.save(user);
  }

  private User findOrCreateEntity(Long telegramId) {
    logger.debug("[Processor] Buscando usuario con telegramId: {}", telegramId);

    return userRepository.getByTelegramId(telegramId)
      .orElseGet(() -> {
        logger.info(
          "[Processor] Usuario no encontrado. Creando nuevo usuario para telegramId: {}",
          telegramId
        );

        return userRepository.save(
          User.createNewTelegramUser(telegramId)
        );
      });
  }
}
