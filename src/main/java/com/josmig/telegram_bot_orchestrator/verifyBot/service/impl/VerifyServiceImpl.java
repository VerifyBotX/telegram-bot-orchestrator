package com.josmig.telegram_bot_orchestrator.verifyBot.service.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.client.NewsVerificationClient;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.VerificationResult;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.VerifyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VerifyServiceImpl implements VerifyService {

  private final NewsVerificationClient newsVerificationClient;

  @Override
  public VerificationResult verify(String news) {
    if (news == null || news.isBlank()) {
      return VerificationResult.EMPTY;
    }

    boolean isReal = newsVerificationClient.verifyNews(news);

    return isReal
      ? VerificationResult.REAL
      : VerificationResult.FAKE;
  }
}