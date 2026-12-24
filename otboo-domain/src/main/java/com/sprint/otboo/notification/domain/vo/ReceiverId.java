package com.sprint.otboo.notification.domain.vo;

import java.util.UUID;

public record ReceiverId(UUID value) {

  public ReceiverId {
    if (value == null) {
      throw new IllegalArgumentException("커스텀 예외로 전환 예정");
    }
  }

  public static ReceiverId of(UUID value) {
    return new ReceiverId(value);
  }
}
