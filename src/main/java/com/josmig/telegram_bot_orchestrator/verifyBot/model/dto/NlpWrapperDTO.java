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
public class NlpWrapperDTO {

  @JsonProperty("resultado")
  private NlpProcessorResDTO result;
  @JsonProperty("esPoliticaPeruana")
  private Boolean esPoliticaPeruana;
  @JsonProperty("mensaje")
  private String mensaje;
}
