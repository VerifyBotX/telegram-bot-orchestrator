package com.josmig.telegram_bot_orchestrator.verifyBot.service.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.client.MediaTextExtractorClient;
import com.josmig.telegram_bot_orchestrator.verifyBot.client.NewsVerificationClient;
import com.josmig.telegram_bot_orchestrator.verifyBot.client.TelegramFileClient;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpProcessorResDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpWrapperDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.VerificationResultDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.IVerificationService;
import com.josmig.telegram_bot_orchestrator.verifyBot.exception.NonPoliticalNewsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VerificationServiceImpl implements IVerificationService {

  private static final String REAL_RESULT = "VERDADERA";

  private final TelegramFileClient telegramFileClient;
  private final MediaTextExtractorClient mediaTextExtractorClient;
  private final NewsVerificationClient newsVerificationClient;

  @Override
  public VerificationResultDTO verifyText(String news) {
    if (news == null || news.isBlank()) {
      throw new IllegalArgumentException("Ingresa una noticia con texto para verificar");
    }
    return verifyExtractedText(news.trim());
  }

  @Override
  public VerificationResultDTO verifyImage(String fileId) {
    byte[] fileBytes = telegramFileClient.downloadFile(fileId);
    String extractedText = mediaTextExtractorClient.extractTextFromImage(fileBytes);
    return verifyExtractedText(extractedText);
  }

  @Override
  public VerificationResultDTO verifyAudio(String fileId) {
    byte[] fileBytes = telegramFileClient.downloadFile(fileId);
    String extractedText = mediaTextExtractorClient.extractTextFromAudio(fileBytes);
    return verifyExtractedText(extractedText);
  }

  private VerificationResultDTO verifyExtractedText(String text) {
    NlpWrapperDTO response = newsVerificationClient.verifyNews(text);

    if (!Boolean.TRUE.equals(response.getEsPoliticaPeruana())) {
      throw new NonPoliticalNewsException(
              response.getMensaje() != null
                      ? response.getMensaje()
                      : "La noticia no corresponde al ámbito político peruano, ingrese otra noticia."
      );
    }

    if (response.getResult() == null) {
      throw new IllegalStateException(
              "El servicio de verificación no devolvió resultado"
      );
    }

    return new VerificationResultDTO(
            text,
            response,
            isRealNews(response.getResult())
    );
  }

  private boolean isRealNews(NlpProcessorResDTO result) {
    int realVotes = 0;
    realVotes += isReal(result.getNaiveBayes()) ? 1 : 0;
    realVotes += isReal(result.getSVM()) ? 1 : 0;
    realVotes += isReal(result.getRandomForest()) ? 1 : 0;
    return realVotes >= 2;
  }

  private boolean isReal(String value) {
    return REAL_RESULT.equalsIgnoreCase(value);
  }
}
