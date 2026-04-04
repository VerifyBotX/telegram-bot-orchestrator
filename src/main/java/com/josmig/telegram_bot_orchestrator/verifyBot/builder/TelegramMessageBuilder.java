package com.josmig.telegram_bot_orchestrator.verifyBot.builder;

import org.telegram.telegrambots.meta.api.methods.ParseMode;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;

public class TelegramMessageBuilder {

  private final SendMessage message;

  private TelegramMessageBuilder(String chatId) {
    this.message = new SendMessage();
    this.message.setChatId(chatId);
    this.message.setParseMode(ParseMode.MARKDOWN);
  }

  public static TelegramMessageBuilder forChatId(String chatId ) {
    return new TelegramMessageBuilder( chatId );
  }

  public static TelegramMessageBuilder forUser(String chatId) {
    return new TelegramMessageBuilder(String.valueOf(chatId));
  }

  public TelegramMessageBuilder withText(String text) {
    this.message.setText(text);
    return this;
  }

  public TelegramMessageBuilder withReplyMarkup(ReplyKeyboard replyKeyboard) {
    this.message.setReplyMarkup(replyKeyboard);
    return this;
  }

  public TelegramMessageBuilder disableWebPagePreview(boolean disable) {
    this.message.setDisableWebPagePreview(disable);
    return this;
  }

  public TelegramMessageBuilder disableNotification(boolean disable) {
    this.message.setDisableNotification(disable);
    return this;
  }

  public TelegramMessageBuilder replyToMessageId(Integer messageId) {
    this.message.setReplyToMessageId(messageId);
    return this;
  }

  public SendMessage build() {
    return this.message;
  }
}