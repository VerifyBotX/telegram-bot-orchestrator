package com.josmig.telegram_bot_orchestrator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class TelegramBotOrchestratorApplication {

	public static void main(String[] args) {
		SpringApplication.run(TelegramBotOrchestratorApplication.class, args);
	}

}