package com.josmig.telegram_bot_orchestrator.config;

import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Component
@ConfigurationProperties(prefix = "verifyBot")
public class BotConfiguration {
  private String name;
  private String token;
  private String url;
}