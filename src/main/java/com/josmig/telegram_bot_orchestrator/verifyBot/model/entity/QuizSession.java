package com.josmig.telegram_bot_orchestrator.verifyBot.model.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Table(name = "quiz_session")
public class QuizSession {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne
  @JoinColumn(name = "user_id", nullable = false)
  private Users user;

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
}
