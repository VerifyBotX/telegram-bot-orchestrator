package com.josmig.telegram_bot_orchestrator.verifyBot.mapper;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.ProcessedUpdate;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.MessageType;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class UpdateMapper {

  public ProcessedUpdate toDto(Update update) {
    var builder = ProcessedUpdate.builder();

    if (update.hasMessage()) {
      Message msg = update.getMessage();
      builder.chatId(msg.getChatId())
        .userId(msg.getFrom().getId())
        .username(msg.getFrom().getUserName());

      if (msg.hasText()) {
        builder.type(MessageType.TEXT)
          .text(msg.getText());
      } else if(msg.hasPhoto()) {
        // Tomamos la versión más grande de la foto (última en la lista)
        String fid = msg.getPhoto().get(msg.getPhoto().size() - 1).getFileId();
        builder.type(MessageType.PHOTO)
          .fileId(fid)
          .text(msg.getCaption() == null ? "" : msg.getCaption());
      } else if(msg.hasVideo()) {
        builder.type(MessageType.VIDEO)
          .fileId(msg.getVideo().getFileId())
          .text(msg.getCaption() == null ? "" : msg.getCaption());
      } else if(msg.hasVoice()) {
        builder.type(MessageType.VOICE)
          .fileId(msg.getVoice().getFileId())
          .text(msg.getCaption() == null ? "" : msg.getCaption());
      } else if (msg.hasAudio()) {
        builder.type(MessageType.AUDIO)
          .fileId(msg.getAudio().getFileId())
          .text(msg.getCaption() == null ? "" : msg.getCaption());
      }
    } else if(update.hasCallbackQuery()) {
      builder.type(MessageType.CALLBACK)
        .chatId(update.getCallbackQuery().getMessage().getChatId())
        .userId(update.getCallbackQuery().getFrom().getId())
        .callbackData(update.getCallbackQuery().getData());
    }
    return builder.build();
  }
}