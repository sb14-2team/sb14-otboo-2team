package com.sprint.otboo.follow.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.follow.domain.exception.SelfFollowException;
import com.sprint.otboo.follow.domain.vo.FolloweeId;
import com.sprint.otboo.follow.domain.vo.FollowerId;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FollowTest {

  private final FollowerId follower = FollowerId.of(UUID.randomUUID());
  private final FolloweeId followee = FolloweeId.of(UUID.randomUUID());

  @Test
  void 다른_사용자를_팔로우할_수_있다() {
    Follow follow = Follow.create(follower, followee);

    assertThat(follow.getFollowerId()).isEqualTo(follower);
    assertThat(follow.getFolloweeId()).isEqualTo(followee);
  }

  @Test
  void 자기_자신은_팔로우할_수_없다() {
    UUID me = UUID.randomUUID();

    assertThatThrownBy(() -> Follow.create(FollowerId.of(me), FolloweeId.of(me)))
        .isInstanceOf(SelfFollowException.class)
        .hasMessage("자기 자신은 팔로우할 수 없습니다.");
  }

  @Test
  void 팔로우한_사람이면_true를_반환한다() {
    Follow follow = Follow.create(follower, followee);

    assertThat(follow.isFollower(follower)).isTrue();
  }

  @Test
  void 팔로우한_사람이_아니면_false를_반환한다() {
    Follow follow = Follow.create(follower, followee);
    FollowerId other = FollowerId.of(UUID.randomUUID());

    assertThat(follow.isFollower(other)).isFalse();
  }
}
