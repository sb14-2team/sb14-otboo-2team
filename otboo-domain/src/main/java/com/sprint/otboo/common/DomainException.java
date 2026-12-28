package com.sprint.otboo.common;

import java.time.Instant;
import java.util.Map;
import lombok.Getter;

@Getter
public abstract class DomainException extends RuntimeException {

  private final Instant timestamp;
  private final Map<String, Object> details;

  protected DomainException(String message, Throwable cause, Map<String, Object> details) {
    this(message, cause, Instant.now(), details);
  }

  private DomainException(
      String message, Throwable cause, Instant timestamp, Map<String, Object> details) {
    super(message, cause);
    this.timestamp = timestamp;
    this.details = details;
  }
}
