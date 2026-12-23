package com.sprint.otboo.common;

import static org.assertj.core.api.Assertions.assertThat;

import com.sprint.otboo.config.JpaAuditingConfig;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import(JpaAuditingConfig.class)
public class BaseEntityTest {

  @PersistenceContext private EntityManager em;

  @Test
  void idGenerator() {
    // given
    TestEntity entity = new TestEntity("tester");

    // when
    em.persist(entity);
    em.flush();

    // then
    assertThat(entity.getId()).isNotNull();
    assertThat(entity.getId().version()).isEqualTo(7);
  }

  @Test
  void timestampTest() {
    // given
    TestEntity entity = new TestEntity("tester");

    // when
    em.persist(entity);
    em.flush();

    // then
    assertThat(entity.getCreatedAt()).isNotNull();
    assertThat(entity.getUpdatedAt()).isEqualTo(entity.getCreatedAt());
  }

  /*
   * Hibernate가 UUID 생성 후 Auditing을 호출하기에 uuid7CreatedAt과
   * createdAt 사이의 시차가 발생함....
   *
   * UUID 생성 시각 -> Auditing 생성 시각 -> SQL insert 시각 ->
   * transaction commit 시각
   *
   *
   * */
  @Test
  void uuid7Timestamp() {
    // given
    TestEntity entity = new TestEntity("tester");

    em.persist(entity);
    em.flush();

    Instant createdAt = entity.getCreatedAt();

    // when
    entity.changeName("updatedTester");
    em.flush();

    Instant updatedAt = entity.getUpdatedAt();

    // then
    UUID uuid7 = entity.getId();
    long uuidCreatedAt = uuid7.getMostSignificantBits() >>> 16;

    assertThat(createdAt).isNotEqualTo(Instant.ofEpochMilli(uuidCreatedAt));
    assertThat(createdAt).isNotEqualTo(updatedAt);
    System.out.println("id = " + uuid7);
    System.out.println("uuidCreatedAt = " + Instant.ofEpochMilli(uuidCreatedAt));
    System.out.println("createdAt = " + createdAt);
  }
}
