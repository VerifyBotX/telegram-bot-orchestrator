package com.josmig.telegram_bot_orchestrator.verifyBot.bot.executor;

import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class SendPhotoExecutor
        implements TelegramMethodExecutor<SendPhoto> {

    @Override
    public Class<SendPhoto> getSupportedClass() {
        return SendPhoto.class;
    }

    @Override
    public void execute(
            TelegramLongPollingBot bot,
            SendPhoto method
    ) throws TelegramApiException {

        bot.execute(method);
    }
}