package com.sprint.otboo.directmessage.domain.vo;

import java.util.UUID;

public record ReceiverId(UUID value) {
  public ReceiverId {
    if (value == null) {
      throw new IllegalArgumentException("받는 사람 ID는 필수입니다.");
    }
  }

  public static ReceiverId of(UUID value) {
    return new ReceiverId(value);
  }
}
