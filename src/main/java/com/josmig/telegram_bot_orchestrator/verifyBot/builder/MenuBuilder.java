package com.josmig.telegram_bot_orchestrator.verifyBot.builder;

import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.BACK_TO_MENU;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.GUIDE_1;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.GUIDE_2;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.GUIDE_3;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.GUIDE_4;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.START_QUIZ;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.SURVEY;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.OPEN_NAME_SETTINGS;
import static com.josmig.telegram_bot_orchestrator.verifyBot.util.CallbackConstants.VERIFY_NEWS;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public class MenuBuilder {

  private MenuBuilder() {
  }

  private static final String SIGUIENTE = "Siguiente";

  public static InlineKeyboardMarkup mainMenu() {
    return TelegramKeyboardBuilder.newKeyboard()
        .addRow()
        .addButton("📝 Realizar cuestionario", START_QUIZ)
        .addRow()
        .addButton("📖 Leer guía", GUIDE_1)
        .addRow()
        .addButton("🔍 Verificar noticia", VERIFY_NEWS)
        .addRow()
        .addButton("📊 Realizar encuesta de satisfacción", SURVEY)
        .addRow()
        .addButton("⚙️ Configuración", OPEN_NAME_SETTINGS)
        .build();
  }

  public static InlineKeyboardMarkup guide(int number) {
    String callback = switch (number) {
      case 2 -> GUIDE_2;
      case 3 -> GUIDE_3;
      case 4 -> GUIDE_4;
      default -> throw new IllegalArgumentException("Número de guía inválido: " + number);
    };

    return TelegramKeyboardBuilder.newKeyboard()
      .addRow()
      .addButton(SIGUIENTE, callback)
      .build();
  }

  public static InlineKeyboardMarkup backToMainMenuButton() {
    return TelegramKeyboardBuilder.newKeyboard()
      .addRow()
      .addButton("⬅️ Volver al menú", BACK_TO_MENU)
      .build();
  }
}