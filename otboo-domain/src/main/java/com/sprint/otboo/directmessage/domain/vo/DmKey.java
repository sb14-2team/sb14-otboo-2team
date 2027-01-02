package com.sprint.otboo.directmessage.domain.vo;

import java.util.UUID;

public record DmKey(String value) {
  private static final String SEPARATOR = "_";

  public DmKey {
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("DM Key는 필수입니다.");
    }
  }

  public static DmKey of(UUID userId, UUID otherUserId) {
    if (userId == null || otherUserId == null) {
      throw new IllegalArgumentException("DM Key를 만들 사용자 ID는 필수입니다.");
    }

    String first = userId.toString();
    String second = otherUserId.toString();

    if (first.compareTo(second) <= 0) {
      return new DmKey(first + SEPARATOR + second);
    }
    return new DmKey(second + SEPARATOR + first);
  }
}
