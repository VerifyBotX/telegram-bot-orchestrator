package com.josmig.telegram_bot_orchestrator.verifyBot.model.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "quiz_answer",
  uniqueConstraints = @UniqueConstraint(columnNames = {"session_id", "news_id"}))
public class QuizAnswer {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "session_id", nullable = false)
  private QuizSession session;

  @ManyToOne
  @JoinColumn(name = "news_id", nullable = false)
  private NewsVerification news;

  @Column(name = "user_answer", nullable = false)
  private boolean userAnswer;

  @Column(name = "is_correct", nullable = false)
  private boolean isCorrect;

  @Column(name = "answered_at", nullable = false)
  private OffsetDateTime answeredAt;
}
