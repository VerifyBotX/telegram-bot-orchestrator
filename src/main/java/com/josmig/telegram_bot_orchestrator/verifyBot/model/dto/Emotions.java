package com.josmig.telegram_bot_orchestrator.verifyBot.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Emotions {
  private String principal;
  private Probabilities probabilities;

  @Setter
  @Getter
  @NoArgsConstructor
  @AllArgsConstructor
  public static class Probabilities {
    private BigDecimal others;
    private BigDecimal joy;
    private BigDecimal sadness;
    private BigDecimal anger;
    private BigDecimal surprise;
    private BigDecimal disgust;
    private BigDecimal fear;
  }
}