package com.sprint.otboo.follow.domain.exception;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FollowNotFoundException extends FollowException {

  private FollowNotFoundException(String message, Map<String, Object> details) {
    super(message, null, details);
  }

  public static FollowNotFoundException of(UUID followId) {
    Map<String, Object> details = new HashMap<>();
    details.put("followId", followId);
    return new FollowNotFoundException("팔로우 정보를 찾을 수 없습니다.", details);
  }
}
