package com.josmig.telegram_bot_orchestrator.verifyBot.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.josmig.telegram_bot_orchestrator.config.BotConfiguration;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class MediaTextExtractorClient {

  private final BotConfiguration botConfiguration;
  private final RestTemplate restTemplate;

  public String extractTextFromImage(byte[] imageBytes) {
    return extractText(
      "/media-text-extractor/extract/image/raw",
      imageBytes,
      "telegram-image.jpg",
      MediaType.IMAGE_JPEG_VALUE
    );
  }

  public String extractTextFromAudio(byte[] audioBytes) {
    return extractText(
      "/media-text-extractor/extract/audio/raw",
      audioBytes,
      "telegram-audio.ogg",
      "audio/ogg"
    );
  }

  private String extractText(String path, byte[] bytes, String filename, String mediaType) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
    headers.set("X-Filename", filename);
    headers.set("X-MediaType", mediaType);

    JsonNode body = restTemplate.postForObject(
      botConfiguration.getMediaTextExtractorUrl() + path,
      new HttpEntity<>(bytes, headers),
      JsonNode.class
    );

    String text = readText(body);
    if (text == null || text.isBlank()) {
      throw new IllegalStateException("No se pudo extraer texto del archivo enviado");
    }
    return text.trim();
  }

  private String readText(JsonNode body) {
    if (body == null || body.isNull()) {
      return null;
    }
    if (body.has("successfully") && !body.path("successfully").asBoolean()) {
      return null;
    }

    JsonNode response = body.path("response");
    for (String field : new String[] {"text", "texto", "transcription", "content"}) {
      JsonNode value = response.path(field);
      if (value.isTextual()) {
        return value.asText();
      }
    }

    if (response.isTextual()) {
      return response.asText();
    }
    return null;
  }
}
