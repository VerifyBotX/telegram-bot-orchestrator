package com.josmig.telegram_bot_orchestrator.verifyBot.builder;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.READ_GUIDE_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.START_QUIZ_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.VERIFY_NEWS_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.OPEN_NAME_SETTINGS_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.SURVEY_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.NEXT_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.BACK_TO_MENU_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.VERY_SATISFIED_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.SATISFIED_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.NEUTRAL_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.UNSATISFIED_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.BACK_TO_MENU;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.GUIDE_1;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.NEUTRAL;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.OPEN_NAME_SETTINGS;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.SATISFIED;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.START_QUIZ;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.SURVEY;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.UNSATISFIED;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.VERY_SATISFIED;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.VERIFY_NEWS;

import com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public class MenuBuilder {

  private MenuBuilder() {
  }

  public static InlineKeyboardMarkup mainMenu() {
    return TelegramKeyboardBuilder.newKeyboard()
        .addRow()
        .addButton(START_QUIZ_TEXT, START_QUIZ)
        .addRow()
        .addButton(READ_GUIDE_TEXT, GUIDE_1)
        .addRow()
        .addButton(VERIFY_NEWS_TEXT, VERIFY_NEWS)
        .addRow()
        .addButton(SURVEY_TEXT, SURVEY)
        .addRow()
        .addButton(OPEN_NAME_SETTINGS_TEXT, OPEN_NAME_SETTINGS)
        .build();
  }

  public static InlineKeyboardMarkup guide(int number) {
    return TelegramKeyboardBuilder.newKeyboard()
      .addRow()
      .addButton(NEXT_TEXT, CallbackConstants.guide(number))
      .build();
  }

  public static InlineKeyboardMarkup backToMainMenuButton() {
    return TelegramKeyboardBuilder.newKeyboard()
      .addRow()
      .addButton(BACK_TO_MENU_TEXT, BACK_TO_MENU)
      .build();
  }

  public static InlineKeyboardMarkup quizAnswerOptions(Long newsId) {
    return TelegramKeyboardBuilder.newKeyboard()
      .addRow()
      .addButton("Real", CallbackConstants.quizAnswer(newsId, true))
      .addButton("Falsa", CallbackConstants.quizAnswer(newsId, false))
      .build();
  }

  public static InlineKeyboardMarkup likertScale() {
    return TelegramKeyboardBuilder.newKeyboard()
      .addRow()
      .addButton(VERY_SATISFIED_TEXT, VERY_SATISFIED)
      .addButton(SATISFIED_TEXT, SATISFIED)
      .addRow()
      .addButton(NEUTRAL_TEXT, NEUTRAL)
      .addButton(UNSATISFIED_TEXT, UNSATISFIED)
      .build();
  }
}
