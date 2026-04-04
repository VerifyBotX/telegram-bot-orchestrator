package com.josmig.telegram_bot_orchestrator.verifyBot.resolver;

import com.josmig.telegram_bot_orchestrator.verifyBot.handler.commandhandler.CommandHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MessageResolver {

  private final List<CommandHandler> handlers;

}