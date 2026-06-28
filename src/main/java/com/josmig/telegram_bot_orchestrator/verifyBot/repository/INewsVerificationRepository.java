package com.josmig.telegram_bot_orchestrator.verifyBot.repository;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.entity.NewsVerification;
import java.util.Collection;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface INewsVerificationRepository extends JpaRepository<NewsVerification, Long> {
  @Query(
    value = """
      SELECT *
      FROM news_verification
      ORDER BY RANDOM()
      LIMIT 1
            """,
    nativeQuery = true
  )
  Optional<NewsVerification> findRandomNews();

  @Query(
    value = """
      SELECT *
      FROM news_verification
      WHERE id NOT IN (:excludedIds)
      ORDER BY RANDOM()
      LIMIT 1
            """,
    nativeQuery = true
  )
  Optional<NewsVerification> findRandomNewsExcluding(@Param("excludedIds") Collection<Long> excludedIds);
}
