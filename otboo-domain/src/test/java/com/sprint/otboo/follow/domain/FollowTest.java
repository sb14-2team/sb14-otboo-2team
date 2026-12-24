package com.sprint.otboo.follow.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.follow.domain.vo.FolloweeId;
import com.sprint.otboo.follow.domain.vo.FollowerId;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FollowTest {

  @Test
  void 다른_사용자를_팔로우할_수_있다() {
    FollowerId follower = FollowerId.of(UUID.randomUUID());
    FolloweeId followee = FolloweeId.of(UUID.randomUUID());

    Follow follow = Follow.create(follower, followee);

    assertThat(follow.getFollowerId()).isEqualTo(follower);
    assertThat(follow.getFolloweeId()).isEqualTo(followee);
  }

  @Test
  void 자기_자신은_팔로우할_수_없다() {
    UUID me = UUID.randomUUID();

    assertThatThrownBy(() -> Follow.create(FollowerId.of(me), FolloweeId.of(me)))
        .isInstanceOf(IllegalArgumentException.class);
  }
}
