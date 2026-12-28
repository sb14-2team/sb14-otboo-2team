package com.sprint.otboo.follow.domain.exception;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class SelfFollowException extends FollowException {

  private SelfFollowException(String message, Map<String, Object> details) {
    super(message, null, details);
  }

  public static SelfFollowException of(UUID userId) {
    Map<String, Object> details = new HashMap<>();
    details.put("userId", userId);
    return new SelfFollowException("자기 자신은 팔로우할 수 없습니다.", details);
  }
}
