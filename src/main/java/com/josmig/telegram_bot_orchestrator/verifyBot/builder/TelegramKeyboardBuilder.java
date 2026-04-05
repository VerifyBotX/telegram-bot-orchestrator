package com.josmig.telegram_bot_orchestrator.verifyBot.builder;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.List;

public class TelegramKeyboardBuilder {

  private final List<List<InlineKeyboardButton>> rows = new ArrayList<>();
  private List<InlineKeyboardButton> currentRow;

  private TelegramKeyboardBuilder() {
    this.currentRow = new ArrayList<>();
  }

  public static TelegramKeyboardBuilder newKeyboard() {
    return new TelegramKeyboardBuilder();
  }

  public TelegramKeyboardBuilder addRow() {
    if(!currentRow.isEmpty()) {
      rows.add(currentRow);
    }
    currentRow = new ArrayList<>();
    return this;
  }

  public TelegramKeyboardBuilder addButton(String text, String callbackData) {
    InlineKeyboardButton button = new InlineKeyboardButton();
    button.setText(text);
    button.setCallbackData(callbackData);
    currentRow.add(button);
    return this;
  }

  public InlineKeyboardMarkup build() {
    if(!currentRow.isEmpty()) {
      rows.add(currentRow);
    }
    InlineKeyboardMarkup keyboard = new InlineKeyboardMarkup();
    keyboard.setKeyboard(rows);
    return keyboard;
  }
}