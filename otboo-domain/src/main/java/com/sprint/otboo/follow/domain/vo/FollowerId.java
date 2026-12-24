package com.sprint.otboo.follow.domain.vo;

import java.util.UUID;

public record FollowerId(UUID value) {

  public FollowerId {
    if (value == null) {
      throw new IllegalArgumentException("팔로우하는 사람의 ID는 필수입니다.");
    }
  }

  public static FollowerId of(UUID value) {
    return new FollowerId(value);
  }
}
