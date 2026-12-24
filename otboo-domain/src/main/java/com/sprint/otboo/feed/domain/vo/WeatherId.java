package com.sprint.otboo.feed.domain.vo;

import java.util.UUID;

public record WeatherId(UUID value) {

  public WeatherId {
    if (value == null) {
      throw new IllegalArgumentException("날씨 ID는 필수입니다.");
    }
  }

  public static WeatherId of(UUID value) {
    return new WeatherId(value);
  }
}
