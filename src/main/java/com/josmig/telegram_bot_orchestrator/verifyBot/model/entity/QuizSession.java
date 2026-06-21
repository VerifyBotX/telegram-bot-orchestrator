package com.josmig.telegram_bot_orchestrator.verifyBot.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.OffsetDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "quiz_session")
public class QuizSession {

  public static final String IN_PROGRESS = "IN_PROGRESS";
  public static final String COMPLETED = "COMPLETED";
  public static final String ABANDONED = "ABANDONED";

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @Column(name = "started_at", nullable = false)
  private OffsetDateTime startedAt;

  @Column(name = "completed_at")
  private OffsetDateTime completedAt;

  @Column(nullable = false)
  private String status;

  @Column(name = "score_correct", nullable = false)
  private Integer scoreCorrect;

  @Column(name = "total_questions", nullable = false)
  private Integer totalQuestions;

  @Column(name = "created_at", nullable = false)
  private OffsetDateTime createdAt;

  @OneToMany(mappedBy = "session")
  private List<QuizAnswer> answers;

  public static QuizSession start(User user, int totalQuestions) {
    OffsetDateTime now = OffsetDateTime.now();
    QuizSession session = new QuizSession();
    session.user = user;
    session.startedAt = now;
    session.status = IN_PROGRESS;
    session.scoreCorrect = 0;
    session.totalQuestions = totalQuestions;
    session.createdAt = now;
    return session;
  }

  public void addScoreIfCorrect(boolean correct) {
    if (correct) {
      this.scoreCorrect++;
    }
  }

  public void complete() {
    this.status = COMPLETED;
    this.completedAt = OffsetDateTime.now();
  }

  public void abandon() {
    this.status = ABANDONED;
  }
}
