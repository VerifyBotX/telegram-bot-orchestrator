package com.josmig.telegram_bot_orchestrator.verifyBot.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class NlpProcessorResDTO {
  @JsonProperty("naiveBayes")
  private String naiveBayes;

  @JsonProperty("SVM")
  private String SVM;

  @JsonProperty("randomForest")
  private String randomForest;

  @JsonProperty("emociones")
  private Emotions emotions;
}
