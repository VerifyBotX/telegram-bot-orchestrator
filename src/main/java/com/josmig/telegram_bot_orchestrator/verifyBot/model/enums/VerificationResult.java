package com.josmig.telegram_bot_orchestrator.verifyBot.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum VerificationResult {

  REAL("La noticia parece verdadera"),
  FAKE("La noticia parece falsa"),
  EMPTY("Ingresa una noticia con texto para verificar");

  private final String message;
}