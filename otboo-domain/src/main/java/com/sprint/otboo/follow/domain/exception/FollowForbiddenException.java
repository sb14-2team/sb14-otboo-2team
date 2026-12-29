package com.sprint.otboo.follow.domain.exception;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FollowForbiddenException extends FollowException {

  private FollowForbiddenException(String message, Map<String, Object> details) {
    super(message, null, details);
  }

  public static FollowForbiddenException of(UUID followId, UUID requesterId) {
    Map<String, Object> details = new HashMap<>();
    details.put("followId", followId);
    details.put("requesterId", requesterId);
    return new FollowForbiddenException("본인이 한 팔로우만 취소할 수 있습니다.", details);
  }
}
