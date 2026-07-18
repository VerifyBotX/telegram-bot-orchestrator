package com.josmig.telegram_bot_orchestrator.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Setter
@Getter
@Component
@ConfigurationProperties(prefix = "verify-bot")
public class BotConfiguration {
  private String name;
  private String token;
  private String mediaTextExtractorUrl;
  private String newsVerificationUrl;
}
