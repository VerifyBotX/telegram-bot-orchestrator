package com.josmig.telegram_bot_orchestrator.verifyBot.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ScoreDTO {
  private String userName;
  private Long totalAnswers;
  private Long correctAnswers;
  private Double accuracyPercentage;
}