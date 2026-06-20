package com.josmig.telegram_bot_orchestrator.verifyBot.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;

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

  public static SurveyResponse create(
    SurveySession session,
    SurveyQuestion question,
    AnswerScale answerScale
  ) {
    SurveyResponse response = new SurveyResponse();
    response.session = session;
    response.question = question;
    response.answerScale = answerScale;
    response.answeredAt = OffsetDateTime.now();
    return response;
  }
}
