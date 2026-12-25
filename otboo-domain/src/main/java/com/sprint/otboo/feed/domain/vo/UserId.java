package com.sprint.otboo.feed.domain.vo;

import java.util.UUID;

public record UserId(UUID value) {

  public UserId {
    if (value == null) {
      throw new IllegalArgumentException("유저 ID는 필수입니다.");
    }
  }

  public static UserId of(UUID value) {
    return new UserId(value);
  }
}
