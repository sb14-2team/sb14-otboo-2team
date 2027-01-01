package com.sprint.otboo.user.domain.vo;

import java.util.UUID;

public record UserId(UUID value) {

  public UserId {
    if (value == null) {
      throw new IllegalArgumentException("사용자 ID는 필수입니다.");
    }
  }

  public static UserId of(UUID value) {
    return new UserId(value);
  }
}
