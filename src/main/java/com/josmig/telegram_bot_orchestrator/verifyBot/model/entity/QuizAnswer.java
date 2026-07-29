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

  public static QuizAnswer create(QuizSession session, NewsVerification news, boolean userAnswer) {
    OffsetDateTime now = OffsetDateTime.now();
    QuizAnswer quizAnswer = new QuizAnswer();
    quizAnswer.session = session;
    quizAnswer.news = news;
    quizAnswer.answeredAt = now;
    quizAnswer.userAnswer = userAnswer;
    quizAnswer.isCorrect = userAnswer == news.isRealNews();
    return quizAnswer;
  }
}
