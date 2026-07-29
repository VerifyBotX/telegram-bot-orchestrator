package com.josmig.telegram_bot_orchestrator.verifyBot.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "news_verification")
public class NewsVerification {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String title;

  @Column(nullable = false)
  private String content;

  @Column(name = "publication_date")
  private OffsetDateTime publicationDate;

  @Column(name = "source_name", length = 150)
  private String sourceName;

  @Column(name = "is_real_news", nullable = false)
  private boolean isRealNews;

  @Column(name = "created_at", nullable = false)
  private OffsetDateTime createdAt;
}
