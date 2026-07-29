package com.josmig.telegram_bot_orchestrator.verifyBot.model.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "users")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "telegram_id", nullable = false, unique = true)
  private Long telegramId;

  @Column(name = "username", length = 100)
  private String username;

  @Column(name = "first_name", length = 100)
  private String firstName;

  @Column(name = "language_code", length = 10)
  private String languageCode;

  @Column(name = "is_bot_blocked", nullable = false)
  private boolean isBotBlocked;

  @Column(name = "first_seen_at", nullable = false)
  private OffsetDateTime firstSeenAt;

  @Column(name = "last_seen_at", nullable = false)
  private OffsetDateTime lastSeenAt;

  @Column(name = "created_at", nullable = false)
  private OffsetDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private OffsetDateTime updatedAt;

  @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private UserState userState;

  @OneToMany(mappedBy = "user")
  private List<SurveySession> surveySessions;

  @OneToMany(mappedBy = "user")
  private List<QuizSession> quizSessions;

  public static User createNewTelegramUser(Long telegramId) {
    OffsetDateTime now = OffsetDateTime.now();
    User user = new User();

    user.telegramId = telegramId;
    user.firstSeenAt = now;
    user.lastSeenAt = now;
    user.createdAt = now;
    user.updatedAt = now;
    user.isBotBlocked = false;

    UserState state = UserState.initial(user);

    user.setUserState(state);

    return user;
  }
}
