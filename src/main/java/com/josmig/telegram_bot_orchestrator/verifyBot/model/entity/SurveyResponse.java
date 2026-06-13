package com.josmig.telegram_bot_orchestrator.verifyBot.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "survey_response",
  uniqueConstraints = @UniqueConstraint(columnNames = {"session_id", "question_id"}))
public class SurveyResponse {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "session_id", nullable = false)
  private SurveySession session;

  @ManyToOne
  @JoinColumn(name = "question_id", nullable = false)
  private SurveyQuestion question;

  @ManyToOne
  @JoinColumn(name = "answer_scale_id", nullable = false)
  private AnswerScale answerScale;

  @Column(name = "answered_at", nullable = false)
  private OffsetDateTime answeredAt;
}
