package com.sprint.otboo.follow.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.config.JpaAuditingConfig;
import com.sprint.otboo.follow.domain.vo.FolloweeId;
import com.sprint.otboo.follow.domain.vo.FollowerId;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

@DataJpaTest
@Import(JpaAuditingConfig.class)
class FollowRepositoryTest {

  @Autowired private FollowRepository followRepository;

  private final FollowerId followerId = FollowerId.of(UUID.randomUUID());
  private final FolloweeId followeeId = FolloweeId.of(UUID.randomUUID());

  @Test
  void 팔로우를_저장하고_다시_조회할_수_있다() {
    // given
    Follow saved = followRepository.saveAndFlush(Follow.create(followerId, followeeId));

    // when
    Follow found = followRepository.findById(saved.getId()).orElseThrow();

    // then
    assertThat(found.getFollowerId()).isEqualTo(followerId);
    assertThat(found.getFolloweeId()).isEqualTo(followeeId);
    assertThat(found.getCreatedAt()).isNotNull();
  }

  @Test
  void 이미_팔로우했으면_true를_반환한다() {
    followRepository.saveAndFlush(Follow.create(followerId, followeeId));

    assertThat(followRepository.existsByFollowerIdAndFolloweeId(followerId, followeeId)).isTrue();
  }

  @Test
  void 팔로우하지_않았으면_false를_반환한다() {
    assertThat(followRepository.existsByFollowerIdAndFolloweeId(followerId, followeeId)).isFalse();
  }

  @Test
  void 같은_사람을_두_번_팔로우하면_DB에서_막힌다() {
    followRepository.saveAndFlush(Follow.create(followerId, followeeId));

    assertThatThrownBy(() -> followRepository.saveAndFlush(Follow.create(followerId, followeeId)))
        .isInstanceOf(DataIntegrityViolationException.class);
  }

  @Test
  void 팔로우를_삭제하면_더_이상_조회되지_않는다() {
    // given
    Follow saved = followRepository.saveAndFlush(Follow.create(followerId, followeeId));

    // when
    followRepository.delete(saved);
    followRepository.flush();

    // then
    assertThat(followRepository.findById(saved.getId())).isEmpty();
  }
}
