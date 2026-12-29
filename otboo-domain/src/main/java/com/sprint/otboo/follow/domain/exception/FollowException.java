package com.sprint.otboo.follow.domain.exception;

import com.sprint.otboo.common.DomainException;
import java.util.Map;

public abstract class FollowException extends DomainException {

  protected FollowException(String message, Throwable cause, Map<String, Object> details) {
    super(message, cause, details);
  }
}
