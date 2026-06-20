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
@Table(name = "answer_scale")
public class AnswerScale {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 60)
  private String label;

  @Column(nullable = false, unique = true)
  private Short value;

  @Column(name = "created_at", nullable = false)
  private OffsetDateTime createdAt;
}
