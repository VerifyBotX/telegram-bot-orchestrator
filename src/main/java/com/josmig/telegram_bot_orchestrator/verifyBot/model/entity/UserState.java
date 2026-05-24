package com.josmig.telegram_bot_orchestrator.verifyBot.model.entity;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UserStateEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "user_state")
public class UserState {

  @Id
  @Column(name = "user_id")
  private Long userId;

  @OneToOne
  @MapsId
  @JoinColumn(name = "user_id")
  private User user;

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  @Column(name = "current_state", nullable = false, columnDefinition = "user_state_enum")
  private UserStateEnum currentState;

  @Column(name = "updated_at", nullable = false)
  private OffsetDateTime updatedAt;

  public static UserState initial(User user) {
    UserState state = new UserState();
    state.user = user;
    state.currentState = UserStateEnum.START;
    state.updatedAt = OffsetDateTime.now();
    return state;
  }
}
