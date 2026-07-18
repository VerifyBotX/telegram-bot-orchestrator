package com.josmig.telegram_bot_orchestrator.verifyBot.service;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.VerificationResultDTO;

public interface IVerificationService {
  VerificationResultDTO verifyText(String news);
  VerificationResultDTO verifyImage(String fileId);
  VerificationResultDTO verifyAudio(String fileId);
}
