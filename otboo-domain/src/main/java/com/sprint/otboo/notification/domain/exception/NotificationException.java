package com.sprint.otboo.notification.domain.exception;

import com.sprint.otboo.common.DomainException;
import java.util.Map;

public abstract class NotificationException extends DomainException {

  protected NotificationException(String message, Throwable cause, Map<String, Object> details) {
    super(message, cause, details);
  }

  protected NotificationException(String message, Map<String, Object> details) {
    this(message, null, details);
  }
}
