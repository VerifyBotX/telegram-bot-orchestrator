package com.josmig.telegram_bot_orchestrator.verifyBot.exception;

public class NonPoliticalNewsException extends RuntimeException {

    public NonPoliticalNewsException(String message) {
        super(message);
    }
}