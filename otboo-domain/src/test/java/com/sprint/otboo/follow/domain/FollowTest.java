package com.sprint.otboo.follow.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;
import org.junit.jupiter.api.Test;

class FollowTest {
  @Test
  void 다른_사용자를_팔로우할_수_있다() {
    UUID follower = UUID.randomUUID();
    UUID followee = UUID.randomUUID();

    Follow follow = Follow.create(follower, followee);

    assertThat(follow.getFollowerId()).isEqualTo(follower);
    assertThat(follow.getFolloweeId()).isEqualTo(followee);
  }

  @Test
  void 자기_자신은_팔로우할_수_없다() {
    UUID me = UUID.randomUUID();

    assertThatThrownBy(() -> Follow.create(me, me)).isInstanceOf(IllegalArgumentException.class);
  }
}
