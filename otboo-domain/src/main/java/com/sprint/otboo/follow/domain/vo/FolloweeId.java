package com.sprint.otboo.follow.domain.vo;

import java.util.UUID;

public record FolloweeId(UUID value) {

  public FolloweeId {
    if (value == null) {
      throw new IllegalArgumentException("팔로우받는 사람의 ID는 필수입니다.");
    }
  }

  public static FolloweeId of(UUID value) {
    return new FolloweeId(value);
  }
}
