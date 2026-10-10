package com.josmig.telegram_bot_orchestrator.verifyBot.builder;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.VERIFY_NEWS_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.ButtonTexts.BACK_TO_MENU_TEXT;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.BACK_TO_MENU;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants.VERIFY_NEWS;

import com.josmig.telegram_bot_orchestrator.verifyBot.util.constants.CallbackConstants;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public class MenuBuilder {

  private MenuBuilder() {
  }

  public static InlineKeyboardMarkup mainMenu() {
    return TelegramKeyboardBuilder.newKeyboard()
        //.addRow()
        //.addButton(START_QUIZ_TEXT, START_QUIZ)
        //.addRow()
        //.addButton(READ_GUIDE_TEXT, GUIDE_1)
        .addRow()
        .addButton(VERIFY_NEWS_TEXT, VERIFY_NEWS)
        //.addRow()
        //.addButton(SURVEY_TEXT, SURVEY)
        //.addRow()
        //.addButton(OPEN_NAME_SETTINGS_TEXT, OPEN_NAME_SETTINGS)
        .build();
  }


  public static InlineKeyboardMarkup backToMainMenuButton() {
    return TelegramKeyboardBuilder.newKeyboard()
      .addRow()
      .addButton(BACK_TO_MENU_TEXT, BACK_TO_MENU)
      .build();
  }
}
