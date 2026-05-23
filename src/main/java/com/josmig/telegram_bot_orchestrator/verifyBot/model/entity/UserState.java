package com.josmig.telegram_bot_orchestrator.verifyBot.model.entity;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "user_state")
public class UserState {

  @Id
  @Column(name = "user_id")
  private Long userId;

  @OneToOne
  @MapsId
  @JoinColumn(name = "user_id")
  private Users user;

  @Enumerated(EnumType.STRING)
  @Column(name = "current_state", nullable = false)
  private UserStateEnum currentState;

  @Column(name = "state_payload", columnDefinition = "jsonb")
  private String statePayload;

  @Column(name = "updated_at", nullable = false)
  private OffsetDateTime updatedAt;
}
