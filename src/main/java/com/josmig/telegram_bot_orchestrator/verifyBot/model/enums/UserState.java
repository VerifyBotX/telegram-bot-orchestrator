package com.josmig.telegram_bot_orchestrator.verifyBot.model.enums;

public enum UserState {
  START,
  VERIFYING_NEWS,
  GLOBAL,

  // QUIZ_STATE
  PLAYING_QUIZ,
  QUIZ_COMPLETED,

  // GUIDE
  READING_GUIDE,

  // SURVEY
  FEEDBACK_SURVEY,

  // REGISTRATION
  ENTER_NAME,
}