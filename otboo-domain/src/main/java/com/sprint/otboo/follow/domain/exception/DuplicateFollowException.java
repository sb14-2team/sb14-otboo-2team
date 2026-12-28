package com.sprint.otboo.follow.domain.exception;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DuplicateFollowException extends FollowException {

  private DuplicateFollowException(String message, Throwable cause, Map<String, Object> details) {
    super(message, cause, details);
  }

  public static DuplicateFollowException of(UUID followerId, UUID followeeId) {
    return of(followerId, followeeId, null);
  }

  public static DuplicateFollowException of(UUID followerId, UUID followeeId, Throwable cause) {
    Map<String, Object> details = new HashMap<>();
    details.put("followerId", followerId);
    details.put("followeeId", followeeId);
    return new DuplicateFollowException("이미 팔로우한 사용자입니다.", cause, details);
  }
}
