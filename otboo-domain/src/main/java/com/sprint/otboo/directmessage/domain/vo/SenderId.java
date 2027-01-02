package com.sprint.otboo.directmessage.domain.vo;

import java.util.UUID;

public record SenderId(UUID value) {
  public SenderId {
    if (value == null) {
      throw new IllegalArgumentException("보낸 사람 ID는 필수입니다.");
    }
  }

  public static SenderId of(UUID value) {
    return new SenderId(value);
  }
}
